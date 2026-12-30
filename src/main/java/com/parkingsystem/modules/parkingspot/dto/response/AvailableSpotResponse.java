package com.parkingsystem.modules.parkingspot.dto.response;

public record AvailableSpotResponse(
        Long id,
        Long areaId,
        String areaName,
        String spotCode
) {

}
