package com.parkingsystem.modules.auth.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(
        @NotBlank(message = "Refresh token cannot be blank")
        String refreshToken
) {
    public RefreshTokenRequest {
        refreshToken = StringUtils.trim(refreshToken);
    }
}
