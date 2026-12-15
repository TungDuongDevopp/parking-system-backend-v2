-- =========================================================
-- V2: Parking core (parking_areas, parking_spots)
-- Target DB: SQL Server
-- =========================================================

CREATE TABLE parking_areas (
    id                   BIGINT IDENTITY(1,1) NOT NULL,
    parking_code         NVARCHAR(30)         NOT NULL,
    name                 NVARCHAR(30)         NOT NULL,
    capacity             INT                  NOT NULL,
    current_occupancy    INT                  NOT NULL,
    location             NVARCHAR(255)        NOT NULL,
    description          NVARCHAR(500)        NULL,
    parking_mode         NVARCHAR(50)         NOT NULL,
    status               NVARCHAR(50)         NOT NULL,
    vehicle_type         NVARCHAR(50)         NOT NULL,
    created_at           DATETIMEOFFSET(6)    NOT NULL,
    created_by           BIGINT               NULL,
    updated_at           DATETIMEOFFSET(6)    NOT NULL,
    updated_by           BIGINT               NULL,
    removed_at           DATETIMEOFFSET(6)    NULL,

    CONSTRAINT pk_parking_areas PRIMARY KEY (id),
    CONSTRAINT uk_parking_areas_parking_code UNIQUE (parking_code),
    CONSTRAINT chk_capacity CHECK (capacity >= 0),
    CONSTRAINT chk_current_occupancy CHECK (current_occupancy >= 0),
    CONSTRAINT chk_occupancy_lte_capacity CHECK (current_occupancy <= capacity)
);

CREATE TABLE parking_spots (
    id                  BIGINT IDENTITY(1,1) NOT NULL,
    parking_area_id     BIGINT               NOT NULL,
    spot_code           NVARCHAR(30)         NOT NULL,
    status              NVARCHAR(50)         NOT NULL,
    created_at          DATETIMEOFFSET(6)    NOT NULL,
    created_by          BIGINT               NULL,
    updated_at          DATETIMEOFFSET(6)    NOT NULL,
    updated_by          BIGINT               NULL,
    removed_at          DATETIMEOFFSET(6)    NULL,

    CONSTRAINT pk_parking_spots PRIMARY KEY (id),
    CONSTRAINT fk_parking_spots_parking_area FOREIGN KEY (parking_area_id) REFERENCES parking_areas (id),
    CONSTRAINT uk_parking_spots_area_id_code UNIQUE (spot_code, parking_area_id)
);
