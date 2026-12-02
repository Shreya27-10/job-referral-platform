package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.dto.LoginRequest;
import com.shreya.job_referral_platform.dto.UserResponse;
import com.shreya.job_referral_platform.entity.User;
import com.shreya.job_referral_platform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody User user){
        return new UserResponse(userService.registerUser(user));
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody LoginRequest request){
        return new UserResponse(userService.login(request.getEmail(), request.getPassword()));
    }
}
