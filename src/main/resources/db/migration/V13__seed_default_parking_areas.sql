-- =========================================================
-- V13: Seed 12 default parking areas
-- Target DB: SQL Server
-- =========================================================

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'CAR_NORM_A1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'CAR_NORM_A1', N'Car Zone A1', 50, 0, N'Zone A - Basement B1', N'Standard indoor parking area for cars', N'INDIVIDUAL', N'ACTIVE', N'CAR', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'CAR_NORM_A2' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'CAR_NORM_A2', N'Car Zone A2', 50, 0, N'Zone A - Basement B2', N'Standard overflow indoor parking area for cars', N'INDIVIDUAL', N'ACTIVE', N'CAR', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'CAR_PRIO_B1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'CAR_PRIO_B1', N'Car Priority B1', 20, 0, N'Zone B - Near Elevator', N'Priority car parking area close to elevator access', N'INDIVIDUAL', N'ACTIVE', N'CAR', N'PRIORITY', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'CAR_VIP_V1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'CAR_VIP_V1', N'Car VIP V1', 15, 0, N'Zone V - Lobby Level', N'VIP car parking area with dedicated security and wide bays', N'INDIVIDUAL', N'ACTIVE', N'CAR', N'VIP', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'MOTO_NORM_C1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'MOTO_NORM_C1', N'Motorbike Zone C1', 150, 0, N'Zone C - Ground Floor North', N'Standard motorcycle parking area', N'CAPACITY', N'ACTIVE', N'MOTORCYCLE', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'MOTO_NORM_C2' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'MOTO_NORM_C2', N'Motorbike Zone C2', 150, 0, N'Zone C - Ground Floor South', N'Standard motorcycle parking area near exit gate', N'CAPACITY', N'ACTIVE', N'MOTORCYCLE', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'MOTO_PRIO_C3' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'MOTO_PRIO_C3', N'Motorbike Priority C3', 40, 0, N'Zone C - Main Gate', N'Priority motorcycle parking area for quick access', N'CAPACITY', N'ACTIVE', N'MOTORCYCLE', N'PRIORITY', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'EMOTO_NORM_D1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'EMOTO_NORM_D1', N'E-Motorbike Zone D1', 80, 0, N'Zone D - Charging Bay', N'Standard electric motorcycle parking with charging outlets', N'CAPACITY', N'ACTIVE', N'ELECTRIC_MOTORCYCLE', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'EMOTO_VIP_D2' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'EMOTO_VIP_D2', N'E-Motorbike VIP D2', 30, 0, N'Zone D - Fast Charge', N'VIP electric motorcycle area with fast-charging stations', N'CAPACITY', N'ACTIVE', N'ELECTRIC_MOTORCYCLE', N'VIP', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'BIKE_NORM_E1' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'BIKE_NORM_E1', N'Bicycle Zone E1', 60, 0, N'Zone E - East Courtyard', N'Standard covered bicycle parking rack area', N'CAPACITY', N'ACTIVE', N'BICYCLE', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'EBIKE_NORM_E2' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'EBIKE_NORM_E2', N'E-Bicycle Zone E2', 50, 0, N'Zone E - Covered Shed', N'Standard electric bicycle parking area', N'CAPACITY', N'ACTIVE', N'ELECTRIC_BICYCLE', N'NORMAL', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM parking_areas WHERE parking_code = N'EBIKE_PRIO_E3' AND removed_at IS NULL)
BEGIN
    INSERT INTO parking_areas (parking_code, name, capacity, current_occupancy, location, description, parking_mode, status, vehicle_type, area_type, created_at, updated_at)
    VALUES (N'EBIKE_PRIO_E3', N'E-Bicycle Priority E3', 25, 0, N'Zone E - Gate Entrance', N'Priority electric bicycle parking near entrance', N'CAPACITY', N'ACTIVE', N'ELECTRIC_BICYCLE', N'PRIORITY', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;
