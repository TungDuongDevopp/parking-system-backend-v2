package com.parkingsystem.modules.role.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoleRequest(
        @NotBlank(message = "Role name cannot be blank")
        @Size(max = 100, message = "Role name maximum 100 characters")
        String name,
        @Size(max = 500, message = "Description maximum 500 characters")
        String description
) {
    public RoleRequest {
        name = StringUtils.normalizeSpaces(name);
        description = StringUtils.trimToNull(description);
    }
}
