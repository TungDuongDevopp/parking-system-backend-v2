package com.parkingsystem.modules.vehicle.dto.request;

import com.parkingsystem.common.util.PlateUtils;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;
import com.parkingsystem.common.validation.NullableSize;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import jakarta.validation.constraints.Size;

public record VehicleUpdateAppearanceRequest(


        @NullableSize(max = 100,message = "Brand must be maximum 100 characters!")
        String brand,

        @NullOrNotBlank(message = "Color can not be blank")
        @Size(max = 50, message = "Color must be maximum 50 characters long!")
        String color,

        @NullableSize(max = 500, message = "Description maximum 500 characters")
        String description

) {
    public VehicleUpdateAppearanceRequest {
        brand = StringUtils.normalizeSpaces(brand);
        color = StringUtils.normalizeSpaces(color);
        description = StringUtils.trim(description);
    }
}
