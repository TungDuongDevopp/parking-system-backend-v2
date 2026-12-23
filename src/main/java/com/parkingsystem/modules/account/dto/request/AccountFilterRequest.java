package com.parkingsystem.modules.account.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.enumerate.AccountStatus;

public record AccountFilterRequest(
        String keyword,
        AccountStatus status,
        Long roleId
) {
    public AccountFilterRequest {
        keyword = StringUtils.trimToNull(keyword);
    }
}
