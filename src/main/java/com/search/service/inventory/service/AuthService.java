package com.search.service.inventory.service;


import org.springframework.stereotype.Service;

import com.search.service.inventory.dto.LoginRequest;
import com.search.service.inventory.entity.User;
import com.search.service.inventory.repository.UserRepository;
import com.search.service.inventory.security.JwtUtil;

import lombok.RequiredArgsConstructor;


@Service
// @RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepo, JwtUtil jwtUtil) {
    this.userRepo = userRepo;
    this.jwtUtil = jwtUtil;
}

    public String login(LoginRequest req) {

        User user = userRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid user"));

        if (!user.getPassword().equals(req.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getUsername(), user.getRole());
        // return "mock-jwt-token"; // Replace with actual token generation
    }
}
