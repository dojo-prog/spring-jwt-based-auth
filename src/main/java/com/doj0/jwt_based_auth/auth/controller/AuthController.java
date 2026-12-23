package com.doj0.jwt_based_auth.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.jwt_based_auth.auth.dto.request.LoginRequest;
import com.doj0.jwt_based_auth.auth.dto.request.RefreshTokenRequest;
import com.doj0.jwt_based_auth.auth.dto.request.RegisterRequest;
import com.doj0.jwt_based_auth.auth.dto.response.AuthResponse;
import com.doj0.jwt_based_auth.auth.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
        @Valid @RequestBody RegisterRequest req
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            authService.register(req)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
        @Valid @RequestBody LoginRequest req
    ) {
        return ResponseEntity.ok(
            authService.login(req)
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(
        @Valid @RequestBody RefreshTokenRequest req
    ) {
        return ResponseEntity.ok(
            authService.refresh(req.getRefreshToken())
        );
    }

    
    @PostMapping("/logout") 
    public ResponseEntity<Void> logout(
        @Valid @RequestBody RefreshTokenRequest req
    ) {
        authService.logout(req.getRefreshToken());

        return ResponseEntity.noContent().build();
    }
}
