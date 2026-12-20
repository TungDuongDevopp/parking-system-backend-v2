package com.parkingsystem.modules.auth.dto;

import com.parkingsystem.modules.auth.entity.TokenType;

public record AuthResponse(
        String accessToken,
        TokenType tokenType,
        long expiresIn
) {}