package com.datasoft.ledgerLogic.server.user.service;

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
import com.datasoft.ledgerLogic.server.file.ImageService;
import com.datasoft.ledgerLogic.server.role.Task;
import com.datasoft.ledgerLogic.server.role.TaskService;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.user.repository.ModifiedInfoHistoryRepository;
import com.datasoft.ledgerLogic.server.user.repository.UsersRepository;
import com.datasoft.ledgerLogic.server.commons.utils.SmtpEmailService;
import com.datasoft.ledgerLogic.server.commons.utils.Utils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;

import static com.datasoft.ledgerLogic.server.commons.model.Strings.CONTENT_FOR_USER_ACTIVATION;
import static com.datasoft.ledgerLogic.server.commons.model.Strings.SUBJECT_FOR_NEW_USER;


@Slf4j
@Service
public class ModifiedInfoHistoryService {

    @Autowired
    private ModifiedInfoHistoryRepository modifiedInfoHistoryRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private SmtpEmailService emailService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private ImageService imageService;

    @Value("${email_base_url}")
    private String emailBaseUrl;

    public Map<String, Object> saveToTempTable(Object object, Optional<String> reason, ActionModel actionModel, ActionType actionType) {
        Map<String, Object> response = new HashMap<>();
        ObjectMapper Obj = new ObjectMapper();
        String userJsonStr = null;
        try {
            userJsonStr = Obj.writeValueAsString(object);

        } catch (JsonProcessingException e) {
            log.info("Error: " + e.getMessage());
        }
        User currentUser = userService.getCurrentAuthenticatedUser();
        ModifiedInfoHistory modifiedInfoHistory = new ModifiedInfoHistory();
        modifiedInfoHistory.setData(userJsonStr);
        modifiedInfoHistory.setCreatedBy(currentUser);
        modifiedInfoHistory.setReason(reason.orElse(null));
        modifiedInfoHistory.setActionModel(actionModel);
        modifiedInfoHistory.setActionType(actionType);
        modifiedInfoHistory.setApproveStatus(ApproveStatus.PENDING);
        ModifiedInfoHistory modifiedInfoHistory1 = modifiedInfoHistoryRepository.save(modifiedInfoHistory);
        log.info("{} operation done successfully on {}", actionType, actionModel);
        response.put("tempId", modifiedInfoHistory1.getId());
        response.put("status", Boolean.TRUE);
        if (actionModel.equals(ActionModel.USER) && actionType.equals(ActionType.EDIT)) {
            updateModifyInfoHistoryTableWithImage(modifiedInfoHistory1.getId());
        }

        return response;
    }

    private void updateModifyInfoHistoryTableWithImage(Integer id) {
        Optional<ModifiedInfoHistory> modifiedInfoHistory = modifiedInfoHistoryRepository.findById(id);
        if (modifiedInfoHistory.isPresent()) {
            ModifiedInfoHistory existingModifyInfoHistory = modifiedInfoHistory.get();
            ObjectMapper objectMapper = new ObjectMapper();
            try {
                String data = existingModifyInfoHistory.getData();
                User user = objectMapper.readValue(data, User.class);
                if (user.getImage() != null){
                    existingModifyInfoHistory.setImage(user.getImage());
                    modifiedInfoHistoryRepository.save(existingModifyInfoHistory);
                    log.info("Update table row in id: {} and with image id: {}", id, user.getImage().getId());
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public Map<String, Object> changeStatus(Integer tempId, ApproveStatus status, Optional<String> reason) {
        User checker = userService.getCurrentAuthenticatedUser();
        ObjectMapper objectMapper = new ObjectMapper();
        Optional<ModifiedInfoHistory> modifiedInfoHistoryOptional = modifiedInfoHistoryRepository.findById(tempId);

        if (!modifiedInfoHistoryOptional.isPresent()) {
            throw new InvalidActionException(ErrorCodes.MIH_0000);
        }
        ModifiedInfoHistory modifiedInfoHistory = modifiedInfoHistoryOptional.get();
        String data = modifiedInfoHistory.getData();
        if (status == ApproveStatus.REJECTED) {
            modifiedInfoHistory.setApproveStatus(ApproveStatus.REJECTED);
            modifiedInfoHistory.setReason(reason.orElse(null));
            modifiedInfoHistory.setUpdatedBy(checker);
            modifiedInfoHistoryRepository.save(modifiedInfoHistory);
            Map<String, Object> response = new HashMap<>();
            response.put("status", true);
            response.put("message", modifiedInfoHistory.getActionModel() + " is rejected");
            return response;
        } else if (status == ApproveStatus.APPROVED && modifiedInfoHistory.getActionModel() == ActionModel.USER) {
            try {
                User user = objectMapper.readValue(data, User.class);
                // for edit
                if (user.getId() != null) {
                    User existingUser = usersRepository.findById(user.getId()).orElseThrow(() -> new ResourceNotFoundException(user.getId(), ErrorCodes.U_0000));
                    existingUser.setActive(Boolean.TRUE);
                    existingUser.setStatus(UserStatus.ACTIVE);
                    existingUser.setUserName(user.getUserName());
                    existingUser.setEmail(user.getEmail());
                    existingUser.setEmpId(user.getEmpId());
                    existingUser.setDesignation(user.getDesignation());
                    existingUser.setPhoneNumber(user.getPhoneNumber());
                    existingUser.setGender(user.getGender());
                    if (modifiedInfoHistory.getImage() != null) {
                        Image image = imageService.findById(modifiedInfoHistory.getImage().getId());
                        existingUser.setImage(image);
                    }
                    Set<Role> roles = new HashSet<>();
                    user.getRoles().forEach(role -> roles.add(roleRepository.findById(role.getId()).orElseThrow(() -> new ResourceNotFoundException(role.getId(), ErrorCodes.RO_0000))));
                    existingUser.setRoles(roles);
                    existingUser.setImage(modifiedInfoHistory.getImage());
                    existingUser.setIsCAO(user.getIsCAO());
                    existingUser.setUserType(user.getUserType());
                    existingUser.setUpdateBy(modifiedInfoHistory.getCreatedBy());
                    usersRepository.save(existingUser);

                } else {
                    user.setActive(Boolean.TRUE);
                    user.setStatus(UserStatus.ACTIVE);
                    Set<Role> roles = new HashSet<>();
                    user.getRoles().forEach(role -> roles.add(roleRepository.findById(role.getId()).orElseThrow(() -> new ResourceNotFoundException(role.getId(), ErrorCodes.RO_0000))));
                    user.setRoles(roles);
                    user.setImage(modifiedInfoHistory.getImage());
                    user.setCreateBy(modifiedInfoHistory.getCreatedBy());
                    String randomPassword = Utils.getRandomAlphaNumeric();
                    user.setPassword(passwordEncoder.encode(randomPassword));
                    usersRepository.save(user);
                    log.info("User approved with login id: {}", user.getLoginId());
                    String body = String.format(CONTENT_FOR_USER_ACTIVATION, user.getLoginId(), randomPassword,emailBaseUrl);
                    try {
                        emailService.sendEmail(SUBJECT_FOR_NEW_USER, body, new String[]{user.getEmail()}, null, null);
                    } catch (Exception e) {
                        log.info("{}", e.getMessage());
                    }
                }
                modifiedInfoHistory.setApproveStatus(ApproveStatus.APPROVED);
                modifiedInfoHistory.setUpdatedBy(checker);
                modifiedInfoHistory.setApprovedAt(new Date());
                modifiedInfoHistory.setReason(reason.orElse(null));
                modifiedInfoHistoryRepository.save(modifiedInfoHistory);
                // sanitizing the user's password
                user.setPassword("");
                log.info("User: {}", user);
                Map<String, Object> response = new HashMap<>();
                response.put("status", true);
                response.put("message", "User is approved");
                return response;
            } catch (IOException e) {
                log.info(e.getMessage());
            }
        } else if (status == ApproveStatus.APPROVED && modifiedInfoHistory.getActionModel() == ActionModel.ROLE) {
            try {
                Role role = objectMapper.readValue(data, Role.class);
                if (role.getId() != null) {
                    Role existingRole = roleRepository.findById(role.getId()).orElseThrow(() -> new ResourceNotFoundException(role.getId(), ErrorCodes.RO_0000));
                    existingRole.setRoleName(role.getRoleName());
                    Set<Task> tasks = new HashSet<>();
                    role.getTasks().forEach(task -> tasks.add(taskService.findById(task.getId()).orElseThrow(() -> new ResourceNotFoundException(task.getId().toString(), ErrorCodes.T_0000))));
                    existingRole.setTasks(tasks);
                    existingRole.setRoleName(role.getRoleName());
                    existingRole.setCreateBy(role.getCreateBy());
                    existingRole.setUpdateBy(role.getUpdateBy());
                    existingRole.setStatus((short) 1);
                    roleRepository.save(existingRole);
                } else {
                    role.setStatus((short) 1);
                    role.setId(100);
                    roleRepository.save(role);
                }

                modifiedInfoHistory.setUpdatedBy(checker);
                modifiedInfoHistory.setApprovedAt(new Date());
                modifiedInfoHistory.setApproveStatus(ApproveStatus.APPROVED);
                modifiedInfoHistory.setReason(reason.orElse(null));
                modifiedInfoHistoryRepository.save(modifiedInfoHistory);
                log.info("User: {}", role);
                Map<String, Object> response = new HashMap<>();
                response.put("status", true);
                response.put("message", "Role is approved");
                return response;
            } catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        Map<String, Object> response = new HashMap<>();
        response.put("status", false);
        response.put("message", "Invalid approve status " + ApproveStatus.PENDING);
        return response;
    }
}