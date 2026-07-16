package com.archit.libraryhub.controller;

import com.archit.libraryhub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


import com.archit.libraryhub.dto.LoginRequest;
import com.archit.libraryhub.dto.UserRegistrationRequest;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public void registerUser(@Valid @RequestBody UserRegistrationRequest request) {

        userService.registerUser(request);

    }


    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest request) {

        return userService.loginUser(request);

    }


    @GetMapping("/test")
    public String test() {
        return "JWT Authentication Working!";
    }

}