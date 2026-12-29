package com.parkingsystem.modules.role.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import jakarta.validation.constraints.Size;

public record RoleUpdateRequest(
        @Size(max = 100, message = "Role name maximum 100 characters")
        @NullOrNotBlank(message = "Role name cannot be blank")
        String name,

        @Size(max = 500, message = "Description maximum 500 characters")
        String description
) {
    public RoleUpdateRequest {
        name = StringUtils.normalizeSpaces(name);
        description = StringUtils.trim(description);
    }
}
