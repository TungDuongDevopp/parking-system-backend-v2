package com.parkingsystem.modules.vehicle.entity.enumerate;

public enum VehicleType {
    BICYCLE(false),
    ELECTRIC_BICYCLE(false),
    MOTORCYCLE(true),
    ELECTRIC_MOTORCYCLE(true),
    CAR(true);

    private final boolean requiresPlate;

    VehicleType(boolean requiresPlate) {
        this.requiresPlate = requiresPlate;
    }

    public boolean requiresPlate() {
        return requiresPlate;
    }
}
