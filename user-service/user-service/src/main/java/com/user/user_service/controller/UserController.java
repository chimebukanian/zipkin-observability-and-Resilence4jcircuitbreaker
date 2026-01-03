package com.user.user_service.controller;

import com.user.user_service.VO.ResponseTemplateVO;
import com.user.user_service.entity.User;
import com.user.user_service.service.UserService;
import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")

    public User saveUser(@RequestBody User user){
        log.info("saveUser UserController");
        return userService.saveUser(user);
    }
    @GetMapping("/{id}")
    @Observed(
            name = "user.name",
            contextualName = "User-->Dept",
            lowCardinalityKeyValues = {"userType", "userType2"}
    )
    public ResponseTemplateVO getUserwithDepartmnet(@PathVariable Long id) {
        log.info("getUserwithDepartmnet UserController");
        return userService.getUserWithDepartment(id);
    }

}
