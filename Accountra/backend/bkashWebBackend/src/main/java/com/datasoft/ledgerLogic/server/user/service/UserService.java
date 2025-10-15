package com.datasoft.ledgerLogic.server.user.service;

import com.datasoft.ledgerLogic.server.commons.dao.JdbcFunctionDao;
import com.datasoft.ledgerLogic.server.commons.model.Strings;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionModel;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionType;
import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.commons.model.enums.UserStatus;
import com.datasoft.ledgerLogic.server.file.Image;
import com.datasoft.ledgerLogic.server.commons.model.exception.ErrorCodes;
import com.datasoft.ledgerLogic.server.commons.model.exception.InvalidActionException;
import com.datasoft.ledgerLogic.server.commons.model.exception.ResourceNotFoundException;
import com.datasoft.ledgerLogic.server.user.ModifiedInfoHistory;
import com.datasoft.ledgerLogic.server.role.Role;
import com.datasoft.ledgerLogic.server.role.RoleRepository;
import com.datasoft.ledgerLogic.server.role.Task;
import com.datasoft.ledgerLogic.server.role.TaskRepository;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.user.repository.ModifiedInfoHistoryRepository;
import com.datasoft.ledgerLogic.server.user.repository.UsersRepository;
import com.datasoft.ledgerLogic.server.commons.utils.SmtpEmailService;
import com.datasoft.ledgerLogic.server.commons.utils.Utils;
import lombok.extern.slf4j.Slf4j;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static com.datasoft.ledgerLogic.server.commons.model.Strings.*;

@Service
@Slf4j
public class UserService {

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private  SmtpEmailService emailService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ModifiedInfoHistoryService modifiedInfoHistoryService;
    @Autowired
    private ModifiedInfoHistoryRepository modifiedInfoHistoryRepository;
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private Utils utils;
    @Autowired
    private JdbcFunctionDao jdbcFunctionDao;

    @Value("${email_base_url}")
    private String emailBaseUrl;

    public Boolean isLoginIdExist(String loginId) {
        return usersRepository.existsByLoginId(loginId);
    }

    public Boolean isEmpIdExist(String id) {
        return usersRepository.existsByEmpId(id);
    }

    public ResponseEntity<?> getUserInfo(Integer roleId) {
        try {
            User user = getCurrentAuthenticatedUser();
            Map<String, Object> param = new LinkedHashMap<>();
            param.put("userId", user.getId());
            param.put("roleId", roleId);
            String jsonRole = jdbcFunctionDao.getFunctionResult("find_user_role", param);
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> response = new HashMap<>();
            response.put("role", mapper.readValue(jsonRole, Map.class));
            response.put("name", user.getUserName());
            response.put("email", user.getUserName());
            response.put("designation", user.getUserName());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception ex){
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }
    public Map<String, Object> save(User user, Optional<String> reason) {
        if (!utils.hasPermission("/user/add")) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        Map<String, Object> map = new HashMap<>();
        if (isLoginIdExist(user.getLoginId())) {
            Map<String, Object> resMap = new HashMap<>();
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", "Login id already exists");
            return resMap;
        }
        if (isEmpIdExist(user.getEmpId())) {
            Map<String, Object> resMap = new HashMap<>();
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", "Id already exists");
            return resMap;
        }
        Iterable<Role> iterable = roleRepository.findAllById(user.getRoles().stream().map(Role::getId).collect(Collectors.toList()));
        Set<Role> roles = new HashSet<>();
        iterable.iterator().forEachRemaining(roles::add);
        user.setRoles(roles);
        String[] collectedEmails = getSuperAdminEmil().toArray(new String[0]);
        try {
            emailService.sendEmail(SUBJECT_FOR_USER_APPROVAL, String.format(CONTENT_FOR_USER_APPROVAL, user.getLoginId(), emailBaseUrl), collectedEmails, null, null);
        } catch (Exception e) {
            log.info("{}", e.getMessage());
        }

        Map<String, Object> saveToTempTable = modifiedInfoHistoryService.saveToTempTable(user, Optional.ofNullable(reason.orElse(null)), ActionModel.USER, ActionType.ADD);
        if (saveToTempTable.get("status") == Boolean.TRUE) {
            log.info("User save with id : {}", user.getId());
            map.put("loginId", user.getLoginId());
            map.put("tempId", saveToTempTable.get("tempId"));
            map.put("status", Boolean.TRUE);
            map.put("message", "User creation request sent successfully");
        } else {
            map.put("status", Boolean.FALSE);
            map.put("message", "User add failed!");
        }
        return map;
    }

    @Transactional
    public Map<String, Object> update(User user, Optional<String> reason) {
        if (!utils.hasPermission("/user/edit")) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        Map<String, Object> resMap = new HashMap<>();
        if (user.getLoginId().equals(DEFAULT_SYSTEM_ADMIN_USER) || user.getLoginId().equals(DEFAULT_SUPER_ADMIN_USER)) {
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", user.getUserName() + " user is not editable");
            return resMap;
        }
        if (!isLoginIdExist(user.getLoginId())) {
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", "No user found with this login id: " + user.getLoginId());
            return resMap;
        }
        if (user.getRoles().size() == 0) {
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", "User must have minimum 1 role");
            return resMap;
        }

        if (user != null) {
            Map<String, Object> param = new LinkedHashMap<>();
            param.put("userId", user.getId());
            param.put("pType", user.getUserType());
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) jdbcFunctionDao.getProcedureResult("sp_user_type_change_msg", param).get("#result-set-1");
            if(dataList.size() > 0) {
                if (!user.getUserType().equals(dataList.get(0).get("userType").toString())) {
                    resMap.put("status", Boolean.FALSE);
                    resMap.put("message", dataList.get(0).get("message"));
                    return resMap;
                }
            }
        }

        Map<String, Object> map = new HashMap<>();
        String[] emailList = getSuperAdminEmil().toArray(new String[0]);
        String subject = SUBJECT_FOR_USER_UPDATE;
        String body = String.format(CONTENT_FOR_USER_UPDATE, user.getLoginId(), emailBaseUrl);
        try {
            this.emailService.sendEmail(subject, body, emailList, null, null);
        } catch (Exception e) {
            log.info("Exception in email sending: {}", e.getMessage());
        }

        Map<String, Object> saveToTempTable = modifiedInfoHistoryService.saveToTempTable(user, Optional.ofNullable(reason.orElse(null)), ActionModel.USER, ActionType.EDIT);
        if (saveToTempTable.get("status") == Boolean.TRUE) {
            log.info("User save with id : {}", user.getId());
            map.put("status", Boolean.TRUE);
            map.put("loginId", user.getLoginId());
            map.put("tempId", saveToTempTable.get("tempId"));
            map.put("message", "User Update Request is submitted Successfully");
        } else {
            map.put("status", Boolean.FALSE);
            map.put("message", "User edit failed!");
        }

        return map;
    }

    public Optional<User> findById(Integer id) {
        return usersRepository.findById(id);
    }

    public List<Map<String, Object>> findAllUserFromTemp() {
        if (!utils.hasPermission("/user/new")) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        ObjectMapper objectMapper = new ObjectMapper();
        List<ModifiedInfoHistory> modifiedInfoHistoryList = modifiedInfoHistoryRepository.findByActionModelAndApproveStatusOrderByCreatedAtDesc(ActionModel.USER, ApproveStatus.PENDING);
        List<Map<String, Object>> response = new LinkedList<>();
        modifiedInfoHistoryList.forEach(temp -> {
            User user;
            try {
                user = objectMapper.readValue(temp.getData(), User.class);
                Map<String, Object> obj = new HashMap<>();
                obj.put("tempId", temp.getId());
                obj.put("userName", usersRepository.findRealUserName(user.getId()));
                obj.put("designation", user.getDesignation());
                obj.put("empId", user.getEmpId());
                obj.put("email", user.getEmail());
                obj.put("gender", user.getGender());
                obj.put("createdBy", temp.getCreatedBy() != null ? temp.getCreatedBy().getUserName() : null);
                obj.put("createdAt", Utils.formatDateForUserLists(temp.getCreatedAt()));
                if (temp.getActionType().equals(ActionType.ADD)) {
                    obj.put("updatedAt", "");
                }
                else {
                    obj.put("updatedAt", Utils.formatDateForUserLists(temp.getUpdatedAt()));
                }
                obj.put("status", user.getStatus());
                obj.put("loginId",user.getLoginId());
                obj.put("type", temp.getActionType());
                response.add(obj);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
        });
        Collections.sort(response, new Comparator<Map<String, Object>>() {
            public int compare(final Map<String, Object> o1, final Map<String, Object> o2) {
                if(o1!=null && o2!=null && o1.get("userName")!=null && o2.get("userName")!=null) {
                    return o1.get("userName").toString().compareTo(o2.get("userName").toString());
                }
                else return 0;

            }
        });
        log.info("{} users retrieved from database with status", response.size());
        return response;
    }

    public List<Map<String, Object>> findByActiveAndStatus(String status) {
        String url = null;
        if (status.equals("active")) url = "/user/active";
        else if (status.equals("inactive")) url = "/user/inactive";
        else if (status.equals("PERMANENT_INACTIVE")) url = "/user/pinactive";
        if (!utils.hasPermission(url)) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }

        UserStatus userStatus = UserStatus.valueOf(status.toUpperCase());
        List<User> users = usersRepository.findByActiveAndStatusOrderByUserNameAsc(userStatus == UserStatus.ACTIVE, userStatus);
        List<Map<String, Object>> response = users.stream().map(user -> {
            Map<String, Object> obj = new HashMap<>();
            obj.put("id", user.getId());
            obj.put("userName", user.getUserName());
            obj.put("designation", user.getDesignation());
            obj.put("empId", user.getEmpId());
            obj.put("email", user.getEmail());
            obj.put("createdBy", user.getCreateBy() != null ? user.getCreateBy().getUserName() : null);
            obj.put("updatedBy", user.getUpdateBy() != null ? user.getUpdateBy().getUserName() : null);
            obj.put("createdAt", Utils.formatDateForUserLists(user.getCreatedAt()));
            obj.put("updatedAt", Utils.formatDateForUserLists(user.getUpdatedAt()));
            obj.put("status", user.getStatus());
            obj.put("image", user.getImage());
            obj.put("gender", user.getGender());
            obj.put("userType", user.getUserType());
            obj.put("loginId", user.getLoginId());
            return obj;

        }).collect(Collectors.toList());
        log.info("{} users retrieved from database with status {}", response.size(), status);
        return response;
    }

    public Map<String, Object> updateStatus(Integer userId, String status, Optional<String> reason) {
        User user = usersRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException(String.valueOf(userId), ErrorCodes.U_0000));
        Map<String, Object> map = new HashMap<>();
        if (user.getLoginId().equals(DEFAULT_SYSTEM_ADMIN_USER) || user.getLoginId().equals(DEFAULT_SUPER_ADMIN_USER)) {
            map.put("status", Boolean.FALSE);
            map.put("message", user.getUserName() + " user is not editable");
            return map;
        }
        if (user.getStatus().name().equals(status)) {
            map.put("status", Boolean.FALSE);
            map.put("message", "User is already " + status);
            return map;
        }
        UserStatus userStatus = UserStatus.valueOf(status.toUpperCase());
        log.info("User {} is {}", userId, userStatus);
        if (userStatus == UserStatus.PERMANENT_INACTIVE) {
            if (!utils.hasPermission("/user/pinactivated")) {
                throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
            }
            user.setActive(false);
            user.setStatus(UserStatus.PERMANENT_INACTIVE);
            Map<String, Object> res = modifiedInfoHistoryService.saveToTempTable(user, Optional.ofNullable(reason.orElse(null)), ActionModel.USER, ActionType.EDIT);
            if (res.get("tempId") != null) {
                Integer tempId = (Integer) res.get("tempId");
                updateTempTableStatus(tempId);
            }

        } else if (userStatus == UserStatus.ACTIVE) {
            if (!utils.hasPermission("/user/activated")) {
                throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
            }
            user.setActive(true);
            user.setStatus(UserStatus.ACTIVE);
            Map<String, Object> res = modifiedInfoHistoryService.saveToTempTable(user, Optional.ofNullable(reason.orElse(null)), ActionModel.USER, ActionType.EDIT);
            if (res.get("tempId") != null) {
                Integer tempId = (Integer) res.get("tempId");
                updateTempTableStatus(tempId);
                sendMailToUser(user.getEmail(), SUBJECT_FOR_USER_ACTIVATE, String.format(USER_ACTIVATE_MAIL_BODY, user.getLoginId()));
            }
        } else if (userStatus == UserStatus.INACTIVE) {
            if (!utils.hasPermission("/user/inactivated")) {
                throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
            }
            if (user != null) {
                Map<String, Object> param = new LinkedHashMap<>();
                param.put("userId", user.getId());
                param.put("pType", "inactive");
                List<Map<String, Object>> dataList = (List<Map<String, Object>>) jdbcFunctionDao.getProcedureResult("sp_user_type_change_msg", param).get("#result-set-1");
                if (dataList.size()>0) {
                    Map<String, Object> res = new HashMap<>();
                    res.put("status", Boolean.FALSE);
                    res.put("message", dataList.get(0).get("message"));
                    return res;
                }
            }
            user.setActive(false);
            user.setStatus(UserStatus.INACTIVE);
            Map<String, Object> res = modifiedInfoHistoryService.saveToTempTable(user, Optional.ofNullable(reason.orElse(null)), ActionModel.USER, ActionType.EDIT);
            if (res.get("tempId") != null) {
                Integer tempId = (Integer) res.get("tempId");
                updateTempTableStatus(tempId);
                sendMailToUser(user.getEmail(), SUBJECT_FOR_USER_INACTIVATE, String.format(USER_INACTIVATE_MAIL_BODY, user.getLoginId()));
            }
        }
        usersRepository.save(user);
        map.put("status", user.getStatus() == userStatus);
        map.put("message", "User is " + userStatus.name());
        return map;
    }

    public void sendMailToUser(String userEmail, String subject, String body) {
        String[] emailList = new String[]{userEmail};
        try {
            this.emailService.sendEmail(subject, body, emailList, null, null);
        } catch (Exception e) {
            log.info("Exception in email sending: {}", e.getMessage());
        }
    }


    public void updateTempTableStatus(Integer tempId) {
        ModifiedInfoHistory modifiedInfoHistory = modifiedInfoHistoryRepository.findById(tempId).orElseThrow(() -> new ResourceNotFoundException(tempId, ErrorCodes.MIH_0000));
        modifiedInfoHistory.setApproveStatus(ApproveStatus.APPROVED);
        modifiedInfoHistoryRepository.save(modifiedInfoHistory);
        log.info("Modified info history table updated status PENDING to APPROVED in id: {}", tempId);
    }

    public User getCurrentAuthenticatedUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = usersRepository.findByLoginId(username).orElseThrow(() -> new ResourceNotFoundException(username, ErrorCodes.U_0000));
        Set<Role> roles = new HashSet<>();
        String dashboardPrivilege="";
        for(Role role: user.getRoles()){
            if (role.getStatus() == 1) {
                roles.add(role);
                if(Objects.nonNull(role.getTasks())){
                    for(Task task: role.getTasks()){
                        if(task.getIsSubTask() && Objects.nonNull(task.getSuperTask()) && Objects.nonNull(task.getSuperTask().getOperationName()) && Objects.equals(task.getSuperTask().getOperationName(),"dashboard")){
                            if((Objects.equals(dashboardPrivilege,"trainer") || Objects.equals(dashboardPrivilege,"trainee")) && Objects.equals(task.getOperationName(),"admin")){
                                dashboardPrivilege=task.getOperationName();
                            }else if(Objects.equals(dashboardPrivilege,"trainee") && Objects.equals(task.getSuperTask().getOperationName(),"trainer")){
                                dashboardPrivilege=task.getOperationName();
                            }else{
                                dashboardPrivilege=task.getOperationName();
                            }
                        }
                    }
                }
            }
        }
        user.setRoles(roles);
        user.setDashboardPrivilege(dashboardPrivilege);
        return user;
    }

    public Map<String, Object> changeUserStatus(Integer tempId, ApproveStatus status, Optional<String> reason) {
        String url = null;
        if (status.equals(ApproveStatus.APPROVED)) url = "/user/approve";
        if (status.equals(ApproveStatus.REJECTED)) url = "/user/reject";
        if (!utils.hasPermission(url)) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        return modifiedInfoHistoryService.changeStatus(tempId, status, Optional.ofNullable(reason.orElse(null)));
    }

    public Map<String, Object> changePassword(Map<String, Object> map) {
        String oldPassword = (String) map.get("currentPassword");
        String newPassword = (String) map.get("newPassword");
        String confirmPassword = (String) map.get("confirmPassword");
        User currentUser = getCurrentAuthenticatedUser();
        if (oldPassword == null || newPassword == null || confirmPassword == null) {
            return Utils.toResponseAsMap(Boolean.FALSE, "message", INVALID_DATA_INPUT_FORMAT);
        }
        if (!passwordEncoder.matches(oldPassword, currentUser.getPassword())) {
            return Utils.toResponseAsMap(Boolean.FALSE, "message", Strings.CURRENT_PASSWORD_UNMATCHED);
        }
        if (!newPassword.equals(confirmPassword)) {
            return Utils.toResponseAsMap(Boolean.FALSE, "message", Strings.NEW_PASSWORD_UNMATCHED);
        }
        if (newPassword.length() < 4) {
            return Utils.toResponseAsMap(Boolean.FALSE, "message", Strings.PASSWORD_LENGTH_TOO_SHORT);
        }
        String newCryptPass = passwordEncoder.encode(newPassword);
        User user = usersRepository.findByLoginId(currentUser.getLoginId()).orElseThrow(() -> new ResourceNotFoundException(currentUser.getLoginId(), ErrorCodes.U_0000));
        user.setPassword(newCryptPass);
        user = usersRepository.save(user);
        log.info("Password changed successfully for user: {}", user);
        return Utils.toResponseAsMap(Boolean.TRUE, "message", Strings.PASSWORD_CHANGED_SUCCESSFULLY, "id", user.getId());
    }

    public Map<String, Object> forgetPassword(Map<String, Object> map) {
        //get value from the map

        if (StringUtils.isEmpty(map.get("loginId")) || StringUtils.isEmpty(map.get("email"))) {
            log.info("loginId:{},email:{}", map.get("loginId"), map.get("email"));
            //todo: inform shovon vai
            return Utils.toResponseAsMap(Boolean.FALSE, "message", "Login id or email is null");
        }
        //check by loginId
        //Optional<User> userOptional = usersRepository.findByLoginIdAndEmail((String) map.get("loginId"), (String) map.get("email"));
        User user = usersRepository.findByCaseSensitiveLoginIdAndEmail(map.get("loginId").toString(), map.get("email").toString());

        if (Objects.nonNull(user)) {
            //User user = userOptional.get();
            //restrict inactive or permanently inactive user
            if (user.getActive().equals(Boolean.FALSE) || user.getStatus().equals(UserStatus.INACTIVE) || user.getStatus().equals(UserStatus.PERMANENT_INACTIVE)) {
                log.info("User satatus is inactive : {}", map.get("loginId"));
                //todo: inform shovon vai
                return Utils.toResponseAsMap(Boolean.FALSE, "message", USER_INACTIVE);
            }
            //generate new password
            String newPassword = Utils.getRandomAlphaNumeric();
            //hash it
            String newCryptPass = passwordEncoder.encode(newPassword);
            //place it into the db
            user.setPassword(newCryptPass);
            user = usersRepository.save(user);
            //send mail
            String body = String.format(CONTENT_FOR_FORGET_PASSWORD, user.getLoginId(), newPassword,emailBaseUrl);
            try {
                //todo: do not show the log when a mail is sent with password
                //todo: remove the ip: 192.168.200.26
                emailService.sendEmail(SUBJECT_FOR_FORGET_PASSWORD, body, new String[]{user.getEmail()}, null, null);
            } catch (Exception e) {
                log.info("{}", e.getMessage());
            }
            //send the success response
            log.info("userId:{}, loginId:{}, email:{}, status:{},  message:{}", user.getId(), user.getLoginId(), user.getEmail(), Boolean.TRUE, NEW_PASSWORD_SENT);
            return Utils.toResponseAsMap(Boolean.TRUE, "message", Strings.NEW_PASSWORD_SENT);
        } else {
            log.info("loginId:{}, message: {}", map.get("loginId"), Strings.LOGIN_ID_OR_EMAIL_DOES_NOT_MATCH);
            return Utils.toResponseAsMap(Boolean.FALSE, "message", Strings.LOGIN_ID_OR_EMAIL_DOES_NOT_MATCH);
        }
    }

    private Set<String> getSuperAdminEmil() {
        Set<String> emailList;
        Set<Task> tasks = new HashSet<>();
        tasks.add(taskRepository.findByUrl("/user/approve"));
        tasks.add(taskRepository.findByUrl("/user/reject"));
        Set<Role> roles = roleRepository.findByTasksInAndStatus(tasks, (short) 1);
        Set<User> users = usersRepository.findByRolesInAndActive(roles, Boolean.TRUE);
        emailList = users.stream().map(User::getEmail).collect(Collectors.toSet());

        return emailList;
    }

    @Transactional
    public Map<String, Object> fetchEditHistory(Integer tempId) {
        Map<String, Object> resp = new HashMap<>();
        ModifiedInfoHistory modifiedInfoHistory = modifiedInfoHistoryRepository.findById(tempId).orElseThrow(() -> new ResourceNotFoundException(tempId, ErrorCodes.MIH_0000));
        ObjectMapper objectMapper = new ObjectMapper();

        if (modifiedInfoHistory.getActionModel().equals(ActionModel.USER)) {
            User user = null;
            try {
                user = objectMapper.readValue(modifiedInfoHistory.getData(), User.class);
            } catch (IOException e) {
                log.error(e.getMessage());
            }

            if (user != null && modifiedInfoHistory.getActionType().equals(ActionType.ADD)) {
                List<String> roleNames = new ArrayList<>();
                resp.put("empId", user.getEmpId());
                resp.put("userName", user.getUserName());
                resp.put("designation", user.getDesignation());
                resp.put("loginId", user.getLoginId());
                resp.put("email", user.getEmail());
                resp.put("phoneNumber", user.getPhoneNumber());
                resp.put("gender", user.getGender());
                resp.put("userType", user.getUserType());
                Image image = modifiedInfoHistory.getImage();
                if (image != null) {
                    resp.put("image", image.getImagePath());
                } else {
                    resp.put("image", null);
                }
                user.getRoles().forEach(role -> {
                    roleNames.add(role.getRoleName());
                });
                resp.put("roles", roleNames);
                return resp;

            } else if (user != null && modifiedInfoHistory.getActionType().equals(ActionType.EDIT)) {
                User editedUser = user;
                User realUser = usersRepository.findById(user.getId()).orElseThrow(() -> new ResourceNotFoundException(editedUser.getId(), ErrorCodes.U_0000));
                /*
                DiffNode diff = ObjectDifferBuilder.buildDefault().compare(editedUser, realUser);
                if (diff.hasChanges()) {
                    log.info("Changes: {}", diff);
                }
                else {
                    log.info("No changes detected");
                }
                */

                if (!realUser.getEmpId().trim().equals(editedUser.getEmpId().trim())) {
                    Map<String, Object> empId = new HashMap<>();
                    empId.put("beforeEdit", realUser.getEmpId());
                    empId.put("afterEdit", editedUser.getEmpId());
                    resp.put("empId", empId);
                }
                if (!realUser.getUserName().trim().equals(editedUser.getUserName().trim())) {
                    Map<String, Object> username = new HashMap<>();
                    username.put("beforeEdit", realUser.getUserName());
                    username.put("afterEdit", editedUser.getUserName());
                    resp.put("userName", username);
                }
                if (!realUser.getDesignation().trim().equals(editedUser.getDesignation().trim())) {
                    Map<String, Object> designationMap = new HashMap<>();
                    designationMap.put("beforeEdit", realUser.getDesignation());
                    designationMap.put("afterEdit", editedUser.getDesignation());
                    resp.put("designation", designationMap);
                }
                if (!realUser.getEmail().trim().equals(editedUser.getEmail().trim())) {
                    Map<String, Object> emailMap = new HashMap<>();
                    emailMap.put("beforeEdit", realUser.getEmail());
                    emailMap.put("afterEdit", editedUser.getEmail());
                    resp.put("email", emailMap);
                }
                if (!realUser.getPhoneNumber().trim().equals(editedUser.getPhoneNumber().trim())) {
                    Map<String, Object> phoneNumberMap = new HashMap<>();
                    phoneNumberMap.put("beforeEdit", realUser.getPhoneNumber());
                    phoneNumberMap.put("afterEdit", editedUser.getPhoneNumber());
                    resp.put("phoneNumber", phoneNumberMap);
                }
                if (!realUser.getGender().trim().equals(editedUser.getGender().trim())) {
                    Map<String, Object> genderMap = new HashMap<>();
                    genderMap.put("beforeEdit", realUser.getGender());
                    genderMap.put("afterEdit", editedUser.getGender());
                    resp.put("gender", genderMap);
                }
                Image realImage = realUser.getImage();
                Image modifiedImage = modifiedInfoHistory.getImage();
                Map<String, Object> imagePath;
                if (realImage == null && modifiedImage != null) {
                    imagePath = new HashMap<>();
                    imagePath.put("beforeEdit", null);
                    imagePath.put("afterEdit", modifiedImage.getImagePath().trim());
                    resp.put("image", imagePath);
                } else if (realImage != null && modifiedImage == null) {
                    imagePath = new HashMap<>();
                    imagePath.put("beforeEdit", realImage.getImagePath().trim());
                    imagePath.put("afterEdit", null);
                    resp.put("image", imagePath);
                } else if (realImage != null && modifiedImage != null) {
                    imagePath = new HashMap<>();
                    imagePath.put("beforeEdit", realImage.getImagePath().trim());
                    imagePath.put("afterEdit", modifiedImage.getImagePath().trim());
                    if (!realImage.getImagePath().equals(modifiedImage.getImagePath())) {
                        resp.put("image", imagePath);
                    }
                }
                try {
                    if (!realUser.getUserType().trim().equals(editedUser.getUserType().trim())) {
                        Map<String, Object> userTypeMap = new HashMap<>();
                        userTypeMap.put("beforeEdit", realUser.getUserType());
                        userTypeMap.put("afterEdit", editedUser.getUserType());
                        resp.put("userType", userTypeMap);
                    }
                } catch (Exception ex) {
                    log.error(ex.getMessage());
                }

                Set<String> realUserRoles = realUser.getRoles().stream().map(Role::getRoleName).collect(Collectors.toSet());
                Set<String> editedUserRoles = editedUser.getRoles().stream().map(Role::getRoleName).collect(Collectors.toSet());

                if (!realUserRoles.equals(editedUserRoles)) {
                    Map<String, Object> userRoleMap = new HashMap<>();
                    userRoleMap.put("beforeEdit", realUserRoles);
                    userRoleMap.put("afterEdit", editedUserRoles);
                    resp.put("roles", userRoleMap);
                }

                return resp;
            }
        }
        else if (modifiedInfoHistory.getActionModel().equals(ActionModel.ROLE)) {
            Role role = null;
            try {
                role = objectMapper.readValue(modifiedInfoHistory.getData(), Role.class);
            } catch (IOException e) {
                log.error(e.getMessage());
            }
            if (role != null && modifiedInfoHistory.getActionType().equals(ActionType.ADD)) {
                List<String> taskNames = new ArrayList<>();
                resp.put("roleName", role.getRoleName());
                role.getTasks().forEach(task -> {
                    taskNames.add(task.getTaskName());
                });
                resp.put("tasks", taskNames);
                return resp;
            }
            else if (role != null && modifiedInfoHistory.getActionType().equals(ActionType.EDIT)) {
                Role finalRole = role;
                Role realRole = roleRepository.findById(finalRole.getId()).orElseThrow(() -> new ResourceNotFoundException(finalRole.getId(), ErrorCodes.R_0000));
                Map<String, Object> taskMap = new HashMap<>();
                Set<String> beforeEditTasks = realRole.getTasks().stream().map(Task::getTaskName).collect(Collectors.toSet());
                Set<String> afterEditTasks = role.getTasks().stream().map(Task::getTaskName).collect(Collectors.toSet());
                taskMap.put("beforeEdit", beforeEditTasks);
                taskMap.put("afterEdit", afterEditTasks);

                resp.put("roleName", realRole.getRoleName());
                resp.put("tasks", taskMap);
                return resp;
            }
            return resp;
        }

        return resp;
    }

    public boolean validatePassword(String password) {
        return passwordEncoder.matches(password, getCurrentAuthenticatedUser().getPassword());
    }

}
