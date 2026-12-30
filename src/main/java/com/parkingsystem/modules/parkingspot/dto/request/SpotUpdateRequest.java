package com.parkingsystem.modules.parkingspot.dto.request;

import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.common.validation.NullOrNotBlank;

import jakarta.validation.constraints.Size;

public record SpotUpdateRequest(
        @NullOrNotBlank(message = "Spot code can not be blank")
        @Size(max = 30, message = "Spot code maximum 30 characters")
        String spotCode
){
    public SpotUpdateRequest{
        spotCode = StringUtils.normalizeSpaces(spotCode);
    }
}
