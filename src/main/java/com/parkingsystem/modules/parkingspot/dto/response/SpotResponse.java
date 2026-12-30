package com.parkingsystem.modules.parkingspot.dto.response;

import com.parkingsystem.modules.parkingspot.entity.enumerate.ParkingSpotStatus;

public record SpotResponse(
        Long id,
        Long areaId,
        String areaCode,
        String areaName,
        String spotCode,
        ParkingSpotStatus status
) {
}
