package com.parkingsystem.modules.staff.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;

import java.time.LocalDate;

public record StaffFilterRequest(
        String keyword,
        StaffStatus status,
        LocalDate hiredFrom,
        LocalDate hiredTo,
        LocalDate birthdayFrom,
        LocalDate birthdayTo

) {
    public StaffFilterRequest {
        keyword = StringUtils.normalizeSpacesToNull(keyword);
    }
}
