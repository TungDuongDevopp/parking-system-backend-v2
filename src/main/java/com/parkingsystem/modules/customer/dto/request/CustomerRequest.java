package com.parkingsystem.modules.customer.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank(message = "Name can not be null")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Email can not be null")
        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Email maximum 255 characters")
        String email,

        @Size(min = 3, max = 20, message = "Phone number must be between 3 and 20 characters")
        @Pattern(
                regexp = "^(0|\\+84|84)(3[2-9]|5[25689]|7[06-9]|8[1-9]|9[0-9])\\d{7}$",
                message = "Invalid Viet Nam phone format"
        )
        String phone
) {
    public CustomerRequest {
        name = StringUtils.normalizeSpaces(name);
        email = StringUtils.trim(email);
        phone = StringUtils.trimToNull(phone);
    }
}
