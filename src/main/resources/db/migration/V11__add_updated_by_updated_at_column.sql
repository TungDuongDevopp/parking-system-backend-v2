ALTER TABLE vehicles
    ADD updated_at DATETIMEOFFSET(6) NOT NULL
            CONSTRAINT df_vehicles_updated_at DEFAULT SYSDATETIMEOFFSET(),
        updated_by BIGINT NULL;

ALTER TABLE system_configuration
    ADD updated_at DATETIMEOFFSET(6) NOT NULL
            CONSTRAINT df_system_configuration_updated_at DEFAULT SYSDATETIMEOFFSET(),
        updated_by BIGINT NULL;