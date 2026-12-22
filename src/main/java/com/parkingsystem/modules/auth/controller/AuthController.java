package com.parkingsystem.modules.auth.controller;

import com.parkingsystem.common.response.ApiResponse;
import com.parkingsystem.modules.account.dto.response.AccountResponse;
import com.parkingsystem.modules.auth.dto.AuthResponse;
import com.parkingsystem.modules.auth.dto.request.LoginRequest;
import com.parkingsystem.modules.auth.dto.request.RefreshTokenRequest;
import com.parkingsystem.modules.auth.dto.request.RegisterRequest;
import com.parkingsystem.modules.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest loginRequest,
            @RequestHeader(value = HttpHeaders.USER_AGENT, required = false) String userAgent
    ) {
        return ApiResponse.success(authService.login(loginRequest, userAgent), "Login successfully");
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AccountResponse>> register(@Valid @RequestBody RegisterRequest registerRequest) {
        return ApiResponse.created(authService.register(registerRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        return ApiResponse.success(authService.refreshToken(request), "Token refreshed successfully");
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request);
        return ApiResponse.success(null, "Logout successfully");
    }

    @PostMapping("/logout-all")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Void>> logoutAll() {
        authService.logoutAll();
        return ApiResponse.success(null, "Logged out from all devices");
    }
}
