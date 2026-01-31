package com.chetraseng.taskflow_api.controllers;

import com.chetraseng.taskflow_api.dto.requests.LoginRequest;
import com.chetraseng.taskflow_api.dto.requests.RegisterRequest;
import com.chetraseng.taskflow_api.dto.responses.AuthResponse;
import com.chetraseng.taskflow_api.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse res = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(res); // 201 is better for register
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
