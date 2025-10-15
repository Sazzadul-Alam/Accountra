package com.datasoft.ledgerLogic.server.role;

import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.user.service.UserService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@Slf4j
@RequestMapping("/role")
@Api("Operations about role")
public class RoleController {

    @Autowired
    private RoleService roleService;
    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public Map<String, Object> saveRole(@RequestBody Role role, @RequestParam Optional<String> reason) {
        return roleService.save(role, Optional.ofNullable(reason.orElse(null)));
    }

    @PostMapping("/update")
    public Map<String, Object> updateRoleById(@RequestBody Role role, @RequestParam Optional<String> reason) {
         return roleService.update(role, Optional.ofNullable(reason.orElse(null)));
    }

    @PostMapping(value = "/update/status")
    public Map<String, Object> changeUserStatus(@RequestParam Integer roleId, @RequestParam String status) {
        return roleService.updateRoleStatus(roleId, status);
    }

    @GetMapping("/list")
    public List<Role> fetchActiveRoles(@RequestParam short status) {
        return roleService.findByStatus(status);
    }

    @GetMapping("/active")
    public List<Role> findActiveRoles() {
        return roleService.findActiveRoles();
    }

    @GetMapping("/getRoleById/{roleId}")
    public Role findAllTaskByRoleId(@PathVariable Integer roleId) {
        return roleService.findById(roleId);
    }

    @GetMapping(value = "/newRole")
    public List<Map<String, Object>> findAllFromTempTable() {
        return roleService.findAllRoleFromTemp();
    }

    @PostMapping("/status")
    public Map<String,Object> changeRoleStatus(@RequestParam("tempId") Integer tempId, @RequestParam("status") ApproveStatus status, @RequestParam Optional<String> reason){
        return roleService.changeRoleStatus(tempId,status, reason);
    }

    @GetMapping(value = "/editHistory")
    public Map<String, Object> fetchEditHistory(@RequestParam("tempId") Integer tempId) {
        return userService.fetchEditHistory(tempId);
    }


}
