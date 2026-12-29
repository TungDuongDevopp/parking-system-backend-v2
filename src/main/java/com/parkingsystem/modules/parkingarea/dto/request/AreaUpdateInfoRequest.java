package com.parkingsystem.modules.parkingarea.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import com.parkingsystem.common.validation.NullableSize;
import jakarta.validation.constraints.Size;

public record AreaUpdateInfoRequest(
        @NullOrNotBlank(message = "Parking code can not be blank")
        @Size(max = 30, message = "Parking code maximum 30 characters")
        String parkingCode,

        @NullOrNotBlank(message = "Name can not be blank")
        @Size(max = 30, message = "Name maximum 30 characters")
        String name,

        @NullOrNotBlank(message = "Location can not be blank")
        @Size(max = 255, message = "Location maximum 255 characters")
        String location,

        @NullableSize(max = 500, message = "Description maximum 500 characters")
        String description

) {
    public AreaUpdateInfoRequest {
        parkingCode = StringUtils.normalizeSpaces(parkingCode);
        name = StringUtils.normalizeSpaces(name);
        location = StringUtils.normalizeSpaces(location);
        description = StringUtils.trim(description);
    }
}
