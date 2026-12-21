package com.parkingsystem.modules.auth.controller;

import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.auth.dto.AuthResponse;
import com.parkingsystem.modules.auth.dto.request.LoginRequest;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import com.parkingsystem.modules.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ApiResponse.success(authService.login(loginRequest), "Login successfully");
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AccountResponse>> register(@Valid @RequestBody RegisterRequest registerRequest) {
        return ApiResponse.created(authService.register(registerRequest));
    }
}
