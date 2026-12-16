-- =========================================================
-- V4: Parking financial (quotations, subscriptions, subscription_plates, payments, payment_transactions)
-- Target DB: SQL Server
-- =========================================================

CREATE TABLE quotations (
    id            BIGINT IDENTITY(1,1) NOT NULL,
    vehicle_type  NVARCHAR(50)         NOT NULL,
    duration      INT                  NOT NULL,
    price         DECIMAL(10,2)        NOT NULL,
    duration_unit NVARCHAR(50)         NOT NULL,
    created_at    DATETIMEOFFSET(6)    NOT NULL,
    created_by    BIGINT               NULL,
    updated_at    DATETIMEOFFSET(6)    NOT NULL,
    updated_by    BIGINT               NULL,
    removed_at    DATETIMEOFFSET(6)    NULL,

    CONSTRAINT pk_quotations PRIMARY KEY (id),
    CONSTRAINT chk_quotations_price CHECK (price > 0),
    CONSTRAINT chk_quotations_duration CHECK (duration > 0)
);

CREATE UNIQUE NONCLUSTERED INDEX uk_quotations_type_duration_unit_active
    ON quotations (vehicle_type, duration, duration_unit)
    WHERE removed_at IS NULL;

CREATE TABLE subscriptions (
    id                 BIGINT IDENTITY(1,1) NOT NULL,
    total_amount       DECIMAL(10,2)        NOT NULL,
    status             NVARCHAR(50)         NOT NULL,
    has_replaced_plate BIT                  NOT NULL,
    start_time         DATETIMEOFFSET(6)    NOT NULL,
    end_time           DATETIMEOFFSET(6)    NOT NULL,
    customer_id        BIGINT               NOT NULL,
    quotation_id       BIGINT               NOT NULL,
    created_at         DATETIMEOFFSET(6)    NOT NULL,
    created_by         BIGINT               NULL,
    updated_at         DATETIMEOFFSET(6)    NOT NULL,
    updated_by         BIGINT               NULL,

    CONSTRAINT pk_subscriptions PRIMARY KEY (id),
    CONSTRAINT fk_subscriptions_customer FOREIGN KEY (customer_id) REFERENCES customers (id),
    CONSTRAINT fk_subscriptions_quotation FOREIGN KEY (quotation_id) REFERENCES quotations (id),
    CONSTRAINT chk_subscriptions_amount CHECK (total_amount > 0),
    CONSTRAINT chk_subscriptions_date_range CHECK (start_time < end_time)
);

CREATE UNIQUE NONCLUSTERED INDEX uk_subscriptions_customer_open
    ON subscriptions (customer_id)
    WHERE status IN (N'PENDING', N'IN_USE', N'AWAIT_USING');

CREATE TABLE subscription_plates (
    id              BIGINT IDENTITY(1,1) NOT NULL,
    plate           NVARCHAR(20)         NOT NULL,
    subscription_id BIGINT               NOT NULL,
    created_at      DATETIMEOFFSET(6)    NOT NULL,
    created_by      BIGINT               NULL,
    updated_at      DATETIMEOFFSET(6)    NOT NULL,
    updated_by      BIGINT               NULL,

    CONSTRAINT pk_subscription_plates PRIMARY KEY (id),
    CONSTRAINT fk_plates_subscriptions FOREIGN KEY (subscription_id) REFERENCES subscriptions (id),
    CONSTRAINT uk_subscription_plates_sub_plate UNIQUE (subscription_id, plate)
);

CREATE TABLE payments (
    id                 BIGINT IDENTITY(1,1) NOT NULL,
    payment_code       NVARCHAR(50)         NOT NULL,
    payment_method     NVARCHAR(50)         NOT NULL,
    payment_status     NVARCHAR(50)         NOT NULL,
    payment_type       NVARCHAR(50)         NOT NULL,
    expected_amount    DECIMAL(10,2)        NOT NULL,
    received_amount    DECIMAL(10,2)        NULL,
    expires_at         DATETIMEOFFSET(6)    NOT NULL,
    paid_at            DATETIMEOFFSET(6)    NULL,
    description        NVARCHAR(500)        NULL,
    subscription_id    BIGINT               NULL,
    parking_session_id BIGINT               NULL,
    created_at         DATETIMEOFFSET(6)    NOT NULL,
    created_by         BIGINT               NULL,
    updated_at         DATETIMEOFFSET(6)    NOT NULL,
    updated_by         BIGINT               NULL,

    CONSTRAINT pk_payments PRIMARY KEY (id),
    CONSTRAINT fk_payments_subscription FOREIGN KEY (subscription_id) REFERENCES subscriptions (id),
    CONSTRAINT fk_payments_session FOREIGN KEY (parking_session_id) REFERENCES parking_sessions (id),
    CONSTRAINT uk_payments_code UNIQUE (payment_code),
    CONSTRAINT chk_payments_expected CHECK (expected_amount > 0),
    CONSTRAINT chk_payments_received CHECK (received_amount > 0),
    CONSTRAINT chk_payments_target CHECK (
        (subscription_id IS NOT NULL AND parking_session_id IS NULL)
        OR
        (subscription_id IS NULL AND parking_session_id IS NOT NULL)
    )
);

CREATE TABLE payment_transactions (
    id                  BIGINT IDENTITY(1,1) NOT NULL,
    transaction_code    NVARCHAR(100)        NOT NULL,
    amount              DECIMAL(10,2)        NOT NULL,
    transaction_type    NVARCHAR(50)         NOT NULL,
    transaction_status  NVARCHAR(50)         NOT NULL,
    gateway_environment NVARCHAR(50)         NOT NULL,
    gateway_no          NVARCHAR(200)        NULL,
    gateway             NVARCHAR(100)        NOT NULL,
    response_code       NVARCHAR(255)        NULL,
    transaction_time    DATETIMEOFFSET(6)    NULL,
    payment_id          BIGINT               NOT NULL,
    created_at          DATETIMEOFFSET(6)    NOT NULL,

    CONSTRAINT pk_transactions PRIMARY KEY (id),
    CONSTRAINT fk_trans_payment FOREIGN KEY (payment_id) REFERENCES payments (id),
    CONSTRAINT uk_trans_code UNIQUE (transaction_code),
    CONSTRAINT chk_trans_amount CHECK (amount > 0)
);

CREATE UNIQUE INDEX uk_trans_no
    ON payment_transactions (gateway_no)
    WHERE gateway_no IS NOT NULL;

ALTER TABLE parking_sessions
    ADD subscription_id BIGINT NULL,
    CONSTRAINT fk_session_sub FOREIGN KEY (subscription_id) REFERENCES subscriptions (id);
GO

-- Một gói gửi xe không thể có hai Session đang hoạt động
CREATE UNIQUE INDEX uk_ps_subscription_id
    ON parking_sessions (subscription_id)
    WHERE exit_time IS NULL AND subscription_id IS NOT NULL;
