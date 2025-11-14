package com.user.details.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;


import com.user.details.model.User;
import com.user.details.service.UserService;
import java.util.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class UserController {
    private final UserService userService;
    public UserController (UserService userService){
        this.userService = userService;
    }
    @GetMapping("/user/details")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}
