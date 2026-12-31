package com.parkingsystem.modules.staff.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import com.parkingsystem.common.validation.NullableSize;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record StaffUpdateRequest(
        @NullOrNotBlank(message = "Name can not be blank")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        String name,

        @NullOrNotBlank(message = "Email can not be blank")
        @Email(message = "Invalid email format")
        @Size(max = 255, message = "Email maximum 255 characters")
        String email,

        @NullableSize(min = 3, max = 20, message = "Phone number must be between 3 and 20 characters")
        @Pattern(
                regexp = "^(0|\\+84|84)(3[2-9]|5[25689]|7[06-9]|8[1-9]|9[0-9])\\d{7}$",
                message = "Invalid Viet Nam phone format"
        )
        String phone,

        Boolean gender,

        @NullableSize(max = 255 , message = "Address maximum 255 characters")
        String address,

        @PastOrPresent(message = "Hired Date must be in the present or the past.")
        LocalDate hiredDate,

        @Past(message = "Date Of Birth must be in the past")
        LocalDate dateOfBirth
) {
    public StaffUpdateRequest{
        name = StringUtils.normalizeSpaces(name);
        email = StringUtils.trim(email);
        phone = StringUtils.trim(phone);
        address = StringUtils.normalizeSpaces(address);
    }
}
