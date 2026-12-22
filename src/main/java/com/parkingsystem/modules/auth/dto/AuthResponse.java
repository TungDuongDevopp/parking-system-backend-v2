package com.parkingsystem.modules.auth.dto;

import com.parkingsystem.modules.refreshtoken.entity.enumerate.TokenType;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        TokenType tokenType,
        long expiresIn
) {
}
