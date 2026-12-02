package com.shreya.job_referral_platform.dto;

import com.shreya.job_referral_platform.entity.Role;
import com.shreya.job_referral_platform.entity.User;

public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;

    public UserResponse(User user){
        this.id=user.getId();
        this.name=user.getName();
        this.email=user.getEmail();
        this.role=user.getRole();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }
}
