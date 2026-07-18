package com.archit.libraryhub.controller;

import com.archit.libraryhub.dto.*;
import com.archit.libraryhub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


import java.util.List;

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
    public LoginResponse loginUser(@Valid @RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}/role")
    public UpdateRoleResponse updateUserRole(
            @PathVariable Long id,
            @RequestBody UpdateRoleRequest request) {

        return userService.updateUserRole(id, request);
    }

    @DeleteMapping("/{id}")
    public DeletedUserResponse deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }


    @GetMapping("/test")
    public String test() {
        return "JWT Authentication Working!";
    }


    @PostMapping("/refresh")
    public RefreshTokenResponse refreshAccessToken(
            @Valid @RequestBody RefreshTokenRequest request) {

        return userService.refreshAccessToken(request);
    }

    @PostMapping("/logout")
    public LogoutResponse logout(
            @Valid @RequestBody RefreshTokenRequest request) {

        return userService.logout(request);
    }

}