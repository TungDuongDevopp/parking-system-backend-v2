package com.parkingsystem.modules.staff.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record StaffRequest(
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
        String phone,

        @NotNull(message = "Gender can not be null")
        Boolean gender,

        @Size( max = 255 , message = "Address maximum 255 characters")
        String address,

        @NotNull(message = "Hired Date can not be null")
        @PastOrPresent(message = "Hired Date must be in the present or the past.")
        LocalDate hiredDate,

        @Past(message = "Date Of Birth must be in the past")
        LocalDate dateOfBirth,

        @NotNull(message = "Account id can not be null")
        @Positive(message = "Account id must be greater than zero")
        Long accountId

) {
    public StaffRequest {
        name = StringUtils.normalizeSpaces(name);
        email = StringUtils.trim(email);
        phone = StringUtils.trimToNull(phone);
        address = StringUtils.normalizeSpacesToNull(address);
    }
}
