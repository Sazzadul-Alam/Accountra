package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.commons.model.enums.ActionModel;
import com.datasoft.ledgerLogic.server.commons.model.enums.ActionType;
import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.commons.model.exception.ErrorCodes;
import com.datasoft.ledgerLogic.server.commons.model.exception.InvalidActionException;
import com.datasoft.ledgerLogic.server.commons.model.exception.ResourceNotFoundException;
import com.datasoft.ledgerLogic.server.user.ModifiedInfoHistory;
import com.datasoft.ledgerLogic.server.user.repository.ModifiedInfoHistoryRepository;
import com.datasoft.ledgerLogic.server.user.service.ModifiedInfoHistoryService;
import com.datasoft.ledgerLogic.server.commons.utils.Utils;
import lombok.extern.slf4j.Slf4j;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.*;

import static com.datasoft.ledgerLogic.server.commons.model.Strings.*;

@Service
@Slf4j
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private ModifiedInfoHistoryService modifiedInfoHistoryService;
    @Autowired
    private ModifiedInfoHistoryRepository modifiedInfoHistoryRepository;
    @Autowired
    private Utils utils;

    Map<String, Object> map;


    public Boolean isRoleNameExist(String roleName) {
        return roleRepository.existsByRoleName(roleName);
    }

    public Map<String, Object> save(final Role role, Optional<String> reason) {
        if (!utils.hasPermission("/role/add")){
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        if (isRoleNameExist(role.getRoleName())){
            Map<String, Object> resMap = new HashMap<>();
            resMap.put("status", Boolean.FALSE);
            resMap.put("message", "Role name is already exist");
            return resMap;
        }
        map = new HashMap<>();
        final Set<Task> tasks = new HashSet<Task>();
        role.getTasks().forEach(task -> {
            Integer id = task.getId();
            task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(String.valueOf(id), ErrorCodes.T_0000));
            tasks.add(task);
            if (!task.getIsSubTask()) {
                tasks.addAll(taskRepository.findAllBySuperTaskId(task.getId()));
            }
        });
        role.setTasks(tasks);
        Map<String, Object> saveToTempTable = modifiedInfoHistoryService.saveToTempTable(role, Optional.ofNullable(reason.orElse(null)), ActionModel.ROLE, ActionType.ADD);
        if (saveToTempTable.get("status") == Boolean.TRUE) {
            log.info("User save with id : {}", role.getId());
            map.put("status", Boolean.TRUE);
            map.put("message", "Role Creation Request Submitted Successfully");
        }
        else {
            map.put("status", Boolean.FALSE);
            map.put("message", "Role add failed!");
        }
        return map;
    }
    public Map<String, Object> updateRoleStatus(Integer roleId, String status) {
        Map<String, Object> res = new HashMap<>();
        Role role = findById(roleId);
        if (role.getRoleName().equals(SYSTEM_ADMIN) || role.getRoleName().equals(SUPER_ADMIN) || role.getRoleName().equals(MANAGEMENT_PRIVILEGE) || role.getRoleName().equals(TRAINER_PRIVILEGE) || role.getRoleName().equals(TRAINEE_PRIVILEGE)) {
            res.put("status", false);
            res.put("message", role.getRoleName() + " role is not editable");
            return res;
        }
        if (status.equals("ACTIVE")){
            if (!utils.hasPermission("/role/activate")){
                throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
            }
            role.setStatus((short) 1);
            res.put("status", true);
            res.put("message", "Role activated successfully!");
        }
        else if (status.equals("INACTIVE")) {
            if (!utils.hasPermission("/role/inactivate")){
                throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
            }
            role.setStatus((short) 0);
            res.put("status", true);
            res.put("message", "Role inactivated successfully!");
        }
        roleRepository.save(role);

        return res;
    }

    public Map<String, Object> update(Role role, Optional<String> reason) {
        if (!utils.hasPermission("/role/edit")){
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        map = new HashMap<>();
        if (role.getRoleName().toUpperCase().equals(SYSTEM_ADMIN) || role.getRoleName().toUpperCase().equals(SUPER_ADMIN)) {
            map.put("status", Boolean.FALSE);
            map.put("message", role.getRoleName() + " role is not editable");
            return map;
        }

        Role existingRole = roleRepository.findById(role.getId()).orElseThrow(() -> new ResourceNotFoundException(role.getId().toString(), ErrorCodes.U_0000));
        log.info("Existing user data : {}", existingRole);
        log.info("Updated user data came from front: {}", role);
        Map<String, Object> saveToTempTable = modifiedInfoHistoryService.saveToTempTable(role, Optional.ofNullable(reason.orElse(null)), ActionModel.ROLE, ActionType.EDIT);
        if (saveToTempTable.get("status") == Boolean.TRUE) {
            log.info("User save with id : {}", role.getId());
            map.put("status", Boolean.TRUE);
            map.put("message", "Role Update Request Submitted Successfully");
        }
        else {
            map.put("status", Boolean.FALSE);
            map.put("message", "Role edit failed!");
        }
        return map;
    }

    public Role findById(Integer id) {
        return roleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id.toString(), ErrorCodes.RO_0000));
    }

    public List<Role> findByStatus(short status) {
        String url = null;
        if (status == 0) url = "/role/inactive";
        else if (status == 1) url = "/role/active";
        if (!utils.hasPermission(url)) {
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }

        List<Role> filteredRoles = roleRepository.findByStatusOrderByRoleNameAsc(status);

        filteredRoles.forEach(currentRole -> {
            currentRole.setTasks(null);
        });

        return filteredRoles;
    }

    public List<Role> findActiveRoles() {
        return roleRepository.findByStatusOrderByRoleNameAsc((short) 1);
    }

    public List<Map<String, Object>> findAllRoleFromTemp() {
        ObjectMapper objectMapper = new ObjectMapper();
        List<ModifiedInfoHistory> modifiedInfoHistoryList = modifiedInfoHistoryRepository.findByActionModelAndApproveStatusOrderByCreatedAtDesc(ActionModel.ROLE, ApproveStatus.PENDING);
        List<Map<String, Object>> response = new LinkedList<>();
        modifiedInfoHistoryList.forEach(temp -> {
            Role role;
            try {
                role = objectMapper.readValue(temp.getData(), Role.class);
                Map<String, Object> obj = new HashMap<>();
                obj.put("tempId", temp.getId());
                obj.put("roleName", role.getRoleName());
                obj.put("status", role.getStatus());
                obj.put("type", temp.getActionType());
                obj.put("createdAt", temp.getCreatedAt());
                if (temp.getActionType().equals(ActionType.ADD)) {
                    obj.put("updatedAt", "");
                } else {
                    obj.put("updatedAt", temp.getUpdatedAt());
                }
                response.add(obj);
            } catch (IOException e) {
                log.info(e.getMessage());
            }
        });
        Collections.sort(response, new Comparator<Map<String, Object>>() {
            public int compare(final Map<String, Object> o1, final Map<String, Object> o2) {
                if(o1!=null && o2!=null && o1.get("roleName")!=null && o2.get("roleName")!=null) {
                    return o1.get("roleName").toString().compareTo(o2.get("roleName").toString());
                }
                else return 0;
            }
        });
        log.info("{} Role retrieved from database with status", response.size());
        return response;
    }


    public Map<String, Object> changeRoleStatus(Integer id, ApproveStatus status, Optional<String> reason) {
        String url = null;
        if (status.equals(ApproveStatus.APPROVED)) url = "/role/approve";
        if (status.equals(ApproveStatus.REJECTED)) url = "/role/reject";
        if (!utils.hasPermission(url)){
            throw new InvalidActionException(ErrorCodes.PD_0000, PERMISSION_DENIED);
        }
        return modifiedInfoHistoryService.changeStatus(id,status, Optional.ofNullable(reason.orElse(null)));
    }
}
