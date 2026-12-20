package com.parkingsystem.modules.auth.service;

import com.parkingsystem.modules.auth.dto.AuthResponse;
import com.parkingsystem.modules.auth.dto.request.LoginRequest;
import com.parkingsystem.modules.auth.entity.TokenType;
import com.parkingsystem.security.authentication.CustomUserDetails;
import com.parkingsystem.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthResponse login(LoginRequest request) {

        // 1. Xác thực username/password
        UsernamePasswordAuthenticationToken tokenAuth = new UsernamePasswordAuthenticationToken(request.username(), request.password());
        Authentication authentication =
                authenticationManager.authenticate(tokenAuth);
        // 2. Lấy UserDetails từ Authentication
            CustomUserDetails  userDetails = (CustomUserDetails) authentication.getPrincipal();
        // 3. Lấy Account Id
            Long userId = userDetails.getId();
        // 4. Generate Access Token
            String accessToken = jwtService.generateAccessToken(userId);
        // 5. Trả AuthResponse
        return new AuthResponse(accessToken, TokenType.BEARER, jwtService.getAccessTokenExpiresIn());
    }
}
