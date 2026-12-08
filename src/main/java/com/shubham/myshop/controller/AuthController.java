package com.shubham.myshop.controller;

import com.shubham.myshop.dto.*;
import com.shubham.myshop.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/admRegister")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse admRegister(@Valid @RequestBody RegisterRequest request) {
        return authService.admRegister(request);
    }

    @PostMapping("/selRegister")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse selRegister(@Valid @RequestBody RegisterRequest request) {
        return authService.admRegister(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}