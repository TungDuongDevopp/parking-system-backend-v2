package com.parkingsystem.modules.customer.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import com.parkingsystem.common.validation.NullableSize;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerUpdateRequest(

        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        @NullOrNotBlank(message = "Customer name cannot be blank")
        String name,

        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Email maximum 255 characters")
        @NullOrNotBlank(message = "Email cannot be blank")
        String email,

        @NullableSize(min = 3, max = 20, message = "Phone number must be between 3 and 20 characters")
        @Pattern(
                regexp = "^(0|\\+84|84)(3[2-9]|5[25689]|7[06-9]|8[1-9]|9[0-9])\\d{7}$",
                message = "Invalid Viet Nam phone format"
        )
        String phone
) {
    public CustomerUpdateRequest {
        name = StringUtils.normalizeSpaces(name);
        email = StringUtils.trim(email);
        phone = StringUtils.trim(phone);
    }
}
