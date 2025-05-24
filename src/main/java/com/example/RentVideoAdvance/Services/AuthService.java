package com.example.RentVideoAdvance.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.*;

import com.example.RentVideoAdvance.Dto.RegisterRequest;
import com.example.RentVideoAdvance.Entity.*;
import com.example.RentVideoAdvance.Repository.UserRepository;

@Service
public class AuthService {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {
        if (userRepository.findByEmail(request.email).isPresent())
            throw new RuntimeException("Email already exists");

        User user = new User();
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setFirstName(request.firstName);
        user.setLastName(request.lastName);
        user.setRole(request.role != null ? request.role : Role.CUSTOMER);
        return userRepository.save(user);
    }
}

