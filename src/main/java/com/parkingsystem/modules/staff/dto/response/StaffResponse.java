package com.parkingsystem.modules.staff.dto.response;

import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;

import java.time.LocalDate;

public record StaffResponse(
        Long id,
        String name,
        String email,
        String phone,
        Boolean gender,
        String address,
        LocalDate hiredDate,
        LocalDate dateOfBirth,
        StaffStatus status,
        Long accountId
) {
}
