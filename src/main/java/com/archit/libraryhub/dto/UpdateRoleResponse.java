package com.archit.libraryhub.dto;

import com.archit.libraryhub.enums.Role;

public class UpdateRoleResponse {

    private String message;
    private Long userId;
    private Role role;

    public UpdateRoleResponse() {
    }

    public UpdateRoleResponse(String message, Long userId, Role role) {
        this.message = message;
        this.userId = userId;
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}