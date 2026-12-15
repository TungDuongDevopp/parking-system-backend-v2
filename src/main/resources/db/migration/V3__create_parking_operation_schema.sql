-- =========================================================
-- V3: Parking operation (reservations, parking_sessions,parking_session_images,ocr_results)
-- Target DB: SQL Server
-- =========================================================
CREATE TABLE reservations(
    id                   BIGINT IDENTITY(1,1) NOT NULL,
    contact_phone        NVARCHAR(20)         NULL,
    contact_email        NVARCHAR(255)        NOT NULL,
    status               NVARCHAR(50)         NOT NULL,
    reserved_at          DATETIMEOFFSET(6)    NOT NULL,
    expire_at            DATETIMEOFFSET(6)    NOT NULL,
    created_at           DATETIMEOFFSET(6)    NOT NULL,
    customer_id          BIGINT               NOT NULL,
    parking_area_id      BIGINT               NOT NULL,
    parking_spot_id      BIGINT               NULL,
    created_by           BIGINT               NULL,
    updated_at           DATETIMEOFFSET(6)    NOT NULL,
    updated_by           BIGINT               NULL,

    CONSTRAINT pk_reservations PRIMARY KEY (id),
    CONSTRAINT fk_reservations_customer FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT fk_reservations_parking_area FOREIGN KEY (parking_area_id) REFERENCES parking_areas(id),
    CONSTRAINT fk_reservations_parking_spot FOREIGN KEY (parking_spot_id) REFERENCES parking_spots(id),
    CONSTRAINT chk_reservations_date_range CHECK (reserved_at < expire_at)
);

CREATE TABLE parking_sessions(
    id                   BIGINT IDENTITY(1,1) NOT NULL,
    ticket_code          NVARCHAR(30)         NOT NULL,
    entry_time           DATETIMEOFFSET(6)    NOT NULL,
    exit_time            DATETIMEOFFSET(6)    NULL,
    fee                  DECIMAL(10,2)        NULL,
    plate                NVARCHAR(20)         NOT NULL,
    hourly_rate          DECIMAL(10,2)        NOT NULL,
    daily_rate           DECIMAL(10,2)        NOT NULL,
    parking_area_id      BIGINT               NOT NULL,
    parking_spot_id      BIGINT               NULL,
    reservation_id       BIGINT               NULL,
    check_in_staff_id    BIGINT               NOT NULL,
    check_out_staff_id   BIGINT               NULL,
    customer_id          BIGINT               NULL,
    created_at           DATETIMEOFFSET(6)    NOT NULL,
    created_by           BIGINT               NULL,
    updated_at           DATETIMEOFFSET(6)    NOT NULL,
    updated_by           BIGINT               NULL,

    CONSTRAINT pk_parking_sessions PRIMARY KEY (id),
    CONSTRAINT fk_parking_sessions_customer FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT fk_parking_sessions_parking_area FOREIGN KEY (parking_area_id) REFERENCES parking_areas(id),
    CONSTRAINT fk_parking_sessions_parking_spot FOREIGN KEY (parking_spot_id) REFERENCES parking_spots(id),
    CONSTRAINT fk_parking_sessions_check_in_staff FOREIGN KEY(check_in_staff_id) REFERENCES staffs(id),
    CONSTRAINT fk_parking_sessions_check_out_staff FOREIGN KEY(check_out_staff_id) REFERENCES staffs(id),
    CONSTRAINT fk_parking_sessions_reservation FOREIGN KEY(reservation_id) REFERENCES reservations(id),
    CONSTRAINT chk_parking_sessions_date_range CHECK (exit_time IS NULL OR entry_time < exit_time),
    CONSTRAINT uk_parking_sessions_ticket_code UNIQUE(ticket_code)

);
-- Một Spot không thể có hai Session đang hoạt động
    CREATE UNIQUE INDEX uk_ps_active_spot
        ON parking_sessions(parking_spot_id)
        WHERE exit_time IS NULL
      AND parking_spot_id IS NOT NULL;

    -- Một biển số không thể có hai Session đang hoạt động
    CREATE UNIQUE INDEX uk_ps_active_plate
        ON parking_sessions(plate)
        WHERE exit_time IS NULL;

-- Một phiên đặt chỗ không thể có hai Session đang hoạt động
    CREATE UNIQUE INDEX uk_ps_reservation_id
        ON parking_sessions (reservation_id)
        WHERE reservation_id IS NOT NULL;

CREATE TABLE parking_session_images(
    id                   BIGINT IDENTITY(1,1) NOT NULL,
    parking_session_type NVARCHAR(50)         NOT NULL,
    captured_at          DATETIMEOFFSET(6)    NOT NULL,
    parking_session_id   BIGINT               NOT NULL,
    created_at           DATETIMEOFFSET(6)    NOT NULL,
    CONSTRAINT pk_parking_session_images PRIMARY KEY (id),
    CONSTRAINT fk_session_images_session  FOREIGN KEY(parking_session_id) REFERENCES parking_sessions(id)
);

CREATE TABLE ocr_results(
    id                   BIGINT IDENTITY(1,1) NOT NULL,
    detected_plate       NVARCHAR(20)         NOT NULL,
    engine               NVARCHAR(50)         NOT NULL,
    reviewed_at          DATETIMEOFFSET(6)    NULL,
    reviewed_by          BIGINT               NULL,
    confidence           DECIMAL(5,4)         NOT NULL,
    status               NVARCHAR(50)         NOT NULL,
    parking_session_image_id   BIGINT         NOT NULL,
    created_at           DATETIMEOFFSET(6)    NOT NULL,
    CONSTRAINT pk_ocr_results PRIMARY KEY (id),
    CONSTRAINT fk_ocr_results_staff FOREIGN KEY(reviewed_by) REFERENCES  staffs(id),
    CONSTRAINT fk_ocr_results_session_image FOREIGN KEY(parking_session_image_id) REFERENCES parking_session_images(id),
    CONSTRAINT  chk_ocr_results_range_confidence CHECK (confidence BETWEEN 0 AND 1)
);