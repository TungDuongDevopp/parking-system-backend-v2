package com.parkingsystem.security.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "security.jwt")
public record JwtProperties(
        @NotBlank
        @Size(min = 32)
        String secret,
        @NotBlank
        String issuer,
        @Positive
        long accessTokenExpiration,
        @Positive
        long refreshTokenExpiration
) {
}