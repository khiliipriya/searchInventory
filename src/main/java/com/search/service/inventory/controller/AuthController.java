package com.search.service.inventory.controller;

import org.springframework.web.bind.annotation.*;
import com.search.service.inventory.dto.LoginRequest;
import com.search.service.inventory.service.AuthService;

import jakarta.validation.Valid;

@RestController
//?gfx
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    // Constructor injection (correct)
    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest req) {
        return service.login(req);
    }
}