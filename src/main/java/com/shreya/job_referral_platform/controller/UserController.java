package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.config.JwtUtil;
import com.shreya.job_referral_platform.dto.LoginRequest;
import com.shreya.job_referral_platform.dto.LoginResponse;
import com.shreya.job_referral_platform.dto.UserResponse;
import com.shreya.job_referral_platform.entity.User;
import com.shreya.job_referral_platform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil){

        this.userService=userService;
        this.jwtUtil=jwtUtil;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody User user){
        return new UserResponse(userService.registerUser(user));
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        User user = userService.login(request.getEmail(), request.getPassword());
        String token = jwtUtil.generateToken(user);
        return new LoginResponse(token, new UserResponse(user));
    }
}
