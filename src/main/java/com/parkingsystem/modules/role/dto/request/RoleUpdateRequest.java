package com.parkingsystem.modules.role.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RoleUpdateRequest(
        @Size(max = 100, message = "Role name maximum 100 characters")
        @Pattern(regexp = ".*\\S.*", message = "Role name cannot be blank")
        String name,

        @Size(max = 500, message = "Description maximum 500 characters")
        String description
) {
}
