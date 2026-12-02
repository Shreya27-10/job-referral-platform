package com.shreya.job_referral_platform.service;

import com.shreya.job_referral_platform.entity.User;
import com.shreya.job_referral_platform.exception.EmailAlreadyExistsException;
import com.shreya.job_referral_platform.exception.InvalidCredentialsException;
import com.shreya.job_referral_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User registerUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new EmailAlreadyExistsException("Email already registered");

        }
        return userRepository.save(user);
    }

    public User login(String email, String password){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if(!user.getPassword().equals(password)){
            throw new InvalidCredentialsException("Invalid email or password");
        }
        return user;
    }
}
