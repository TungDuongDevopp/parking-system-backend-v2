-- =========================================================
-- V10: Add system_configuration and vehicles tables, drop subscription_plates
-- Target DB: SQL Server
-- =========================================================

DROP TABLE subscription_plates;

CREATE TABLE system_configuration (
    id               BIGINT IDENTITY(1,1) NOT NULL,
    config_key       NVARCHAR(100)        NOT NULL,
    config_value     NVARCHAR(MAX)        NOT NULL,
    description      NVARCHAR(MAX)        NULL,
    config_data_type NVARCHAR(20)         NOT NULL,
    created_at       DATETIMEOFFSET(6)    NOT NULL,
    created_by       BIGINT               NULL,
    removed_at       DATETIMEOFFSET(6)    NULL,
    removed_by       BIGINT               NULL,

    CONSTRAINT pk_system_configuration PRIMARY KEY (id)
);

CREATE UNIQUE INDEX uk_system_configuration_config_key
    ON system_configuration (config_key)
    WHERE removed_at IS NULL;

CREATE TABLE vehicles (
    id              BIGINT IDENTITY(1,1) NOT NULL,
    license_plate   NVARCHAR(20)         NOT NULL,
    vehicle_type    NVARCHAR(50)         NOT NULL,
    priority        NVARCHAR(50)         NOT NULL,
    customer_id     BIGINT               NOT NULL,
    subscription_id BIGINT               NULL,
    created_at      DATETIMEOFFSET(6)    NOT NULL,
    created_by      BIGINT               NULL,
    removed_at      DATETIMEOFFSET(6)    NULL,
    removed_by      BIGINT               NULL,

    CONSTRAINT pk_vehicles PRIMARY KEY (id),
    CONSTRAINT fk_vehicles_customer FOREIGN KEY (customer_id) REFERENCES customers (id),
    CONSTRAINT fk_vehicles_subscription FOREIGN KEY (subscription_id) REFERENCES subscriptions (id)
);

CREATE UNIQUE INDEX uk_vehicles_license_plate
    ON vehicles (license_plate)
    WHERE removed_at IS NULL;
