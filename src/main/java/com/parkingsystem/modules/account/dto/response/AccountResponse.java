package com.parkingsystem.modules.account.dto.response;

import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;

public record AccountResponse(
        Long id,
        String username,
        String email,
        AccountStatus status,
        Long roleId,
        Long avatarFileId
) {
}
