package com.parkingsystem.common.util;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;

import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.Locale;
import java.util.regex.Pattern;

public final class PlateUtils {

    private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^A-Z0-9]");
    private static final Pattern INVALID_INPUT_CHARS = Pattern.compile("[^A-Z0-9.\\-\\s]");
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int PLATE_BYTE_LENGTH = 6;
    // Biển số Ô tô: sê-ri là 1 chữ cái (ví dụ: 30A-123.45, 51A-12345)
    private static final Pattern CAR_PLATE_PATTERN = Pattern.compile(
            "^[1-9][0-9][\\s-]?[A-Z][\\s-]+([0-9]{4,5}|[0-9]{3}[.\\s-][0-9]{2})$",
            Pattern.CASE_INSENSITIVE
    );
    // Biển số Xe máy / Mô tô: sê-ri gồm chữ+số (B1, C2) hoặc 2 chữ cái (<50cc: AA, AB)
    private static final Pattern MOTORBIKE_PLATE_PATTERN = Pattern.compile(
            "^[1-9][0-9][\\s-]?([A-Z][0-9]|[A-Z]{2})[\\s-]+([0-9]{4,5}|[0-9]{3}[.\\s-][0-9]{2})$",
            Pattern.CASE_INSENSITIVE
    );


    // Biển số Xe máy điện: sê-ri MĐ/MD (+ optional số)
    private static final Pattern ELECTRIC_MOTORBIKE_PLATE_PATTERN = Pattern.compile(
            "^[1-9][0-9][\\s-]?M[DĐ][0-9]?[\\s-]+([0-9]{4,5}|[0-9]{3}[.\\s-][0-9]{2})$",
            Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
    );

    private PlateUtils() {
    }

    public static String sanitize(String plate) {
        String stripped = StringUtils.trimToNull(plate);
        if (stripped == null) {
            return null;
        }
        String upper = stripped.toUpperCase(Locale.ROOT).replace('Đ', 'D');
        String cleaned = INVALID_INPUT_CHARS.matcher(upper).replaceAll("");
        return StringUtils.normalizeSpacesToNull(cleaned);
    }

    public static String normalize(String plate) {
        String stripped = StringUtils.trimToNull(plate);
        if (stripped == null) {
            return null;
        }
        String upper = stripped.toUpperCase(Locale.ROOT).replace('Đ', 'D');
        String normalized = NON_ALPHANUMERIC.matcher(upper).replaceAll("");
        return normalized.isEmpty() ? null : normalized;
    }

    public static boolean isValid(String plate, VehicleType vehicleType) {
        if (plate == null || vehicleType == null) {
            return false;
        }
        return switch (vehicleType) {
            case CAR -> isCarPlate(plate);
            case MOTORCYCLE -> isMotorbikePlate(plate);
            case ELECTRIC_MOTORCYCLE -> isElectricMotorbikePlate(plate);
            case BICYCLE, ELECTRIC_BICYCLE -> false;
        };
    }

    public static void validate(String plate, VehicleType vehicleType) {
        if (!isValid(plate, vehicleType)) {
            throw new InvalidRequestException("Invalid license plate for vehicle type: " + vehicleType);
        }
    }

    public static String generatePlateNumber(VehicleType vehicleType) {
        if (vehicleType == null) {
            throw new InvalidRequestException("Vehicle type must not be null");
        }

        return switch (vehicleType) {
            case ELECTRIC_BICYCLE -> "EBIKE_" + generateCommonPlateNumber();
            case BICYCLE -> "BIKE_" + generateCommonPlateNumber();
            default -> throw new InvalidRequestException("Method invalid for vehicle type: " + vehicleType);
        };
    }

    private static boolean isCarPlate(String plate) {
        return plate != null && CAR_PLATE_PATTERN.matcher(plate.strip()).matches();
    }

    private static boolean isMotorbikePlate(String plate) {
        return plate != null && MOTORBIKE_PLATE_PATTERN.matcher(plate.strip()).matches();
    }

    private static boolean isElectricMotorbikePlate(String plate) {
        return plate != null && ELECTRIC_MOTORBIKE_PLATE_PATTERN.matcher(plate.strip()).matches();
    }

    private static String generateCommonPlateNumber() {
        byte [] plateBytes = new byte[PLATE_BYTE_LENGTH];
        SECURE_RANDOM.nextBytes(plateBytes);
        return HexFormat.of().withUpperCase().formatHex(plateBytes);
    }
}
