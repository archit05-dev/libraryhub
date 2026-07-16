package com.archit.libraryhub.controller;

import com.archit.libraryhub.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.archit.libraryhub.dto.LoginRequest;
import com.archit.libraryhub.dto.UserRegistrationRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public void registerUser(@RequestBody UserRegistrationRequest request) {

        userService.registerUser(request);

    }


    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest request) {

        return userService.loginUser(request);

    }

}