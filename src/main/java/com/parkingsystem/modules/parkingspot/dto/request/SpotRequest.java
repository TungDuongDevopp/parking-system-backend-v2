package com.parkingsystem.modules.parkingspot.dto.request;

import com.parkingsystem.common.util.StringUtils;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SpotRequest(
        @NotNull(message = "Area id can not be null")
        @Positive(message = "Area id can greater than zero")
        Long areaId,

        @NotBlank(message = "Spot code can not be blank")
        @Size(max = 30, message = "Spot code maximum 30 characters")
        String spotCode
) {
    public SpotRequest{
        spotCode = StringUtils.normalizeSpaces(spotCode);
    }
}
