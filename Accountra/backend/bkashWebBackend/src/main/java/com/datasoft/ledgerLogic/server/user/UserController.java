package com.datasoft.ledgerLogic.server.user;

import com.datasoft.ledgerLogic.server.commons.model.enums.ApproveStatus;
import com.datasoft.ledgerLogic.server.user.model.User;
import com.datasoft.ledgerLogic.server.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/checkExistOrNot")
    public Boolean checkLoginIdExistOrNot(@RequestParam String userLogId) {
        return userService.isLoginIdExist(userLogId);
    }
    @GetMapping(value = "/info")
    public ResponseEntity<?> getCurrentAuthenticatedUser(@RequestParam(required = false) Integer role) {
//        User user = userService.getCurrentAuthenticatedUser();
//        user.setPassword("");
//        return user;

        return userService.getUserInfo(role);
    }
    @GetMapping("/checkExistOrNot/empId")
    public Boolean checkEmpIdExistOrNot(@RequestParam String userEmpId) {
        return userService.isEmpIdExist(userEmpId);
    }

    @PostMapping(value = "/add")
    public Map<String, Object> add(@RequestBody User user, @RequestParam Optional<String> reason) {
        return userService.save(user, Optional.ofNullable(reason.orElse(null)));
    }

    @GetMapping(value = "/findById/{id}")
    public Optional<User> findById(@PathVariable("id") Integer id) {
        Optional<User> user = userService.findById(id);
        user.get().setPassword("");
        return user;
    }

    @PostMapping(value = "/update")
    public Map<String, Object> update(@RequestBody User user, @RequestParam Optional<String> reason) {
        return userService.update(user, Optional.ofNullable(reason.orElse(null)));
    }

    @PostMapping(value = "/update/status")
    public Map<String, Object> changeUserStatus(@RequestParam Integer userId, @RequestParam String status, @RequestParam Optional<String> reason) {
        return userService.updateStatus(userId, status, reason);
    }

    @GetMapping(value = "/list")
    public List<Map<String, Object>> findByStatus(@RequestParam String status) {
        return userService.findByActiveAndStatus(status);
    }

    @GetMapping(value = "/newUser")
    public List<Map<String, Object>> findAllFromTempTable() {
        return userService.findAllUserFromTemp();
    }



    @PostMapping("/status")
    public Map<String, Object> changeUserStatus(@RequestParam("tempId") Integer tempId, @RequestParam("status") ApproveStatus status, @RequestParam Optional<String> reason) {
        return userService.changeUserStatus(tempId, status, reason);
    }

    @PostMapping(value = "/changePassword")
    public Map<String, Object> changePassword(@RequestBody Map<String, Object> map) {
        return userService.changePassword(map);
    }

    @PostMapping(value = "/forgetPassword")
    public Map<String, Object> forgetPassword(@RequestBody Map<String, Object> map) {
        return userService.forgetPassword(map);
    }

    @PostMapping(value = "/validatePassword")
    public boolean validatePassword(@RequestParam String password) {
        return userService.validatePassword(password);
    }

    @GetMapping(value = "/editHistory")
    public Map<String, Object> fetchEditHistory(@RequestParam("tempId") Integer tempId) {
        return userService.fetchEditHistory(tempId);
    }


}
