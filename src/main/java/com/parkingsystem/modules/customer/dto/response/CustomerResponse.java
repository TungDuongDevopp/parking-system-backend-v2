package com.parkingsystem.modules.customer.dto.response;

public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phone,
        Long accountId

) {
}
