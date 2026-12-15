-- =========================================================
-- V1: Identity & Profile Schema (roles, accounts, customers, staffs)
-- Target DB: SQL Server
-- =========================================================

CREATE TABLE roles (
    id          BIGINT IDENTITY(1,1) NOT NULL,
    name        NVARCHAR(100)        NOT NULL,
    description NVARCHAR(500)        NULL,
    created_at  DATETIMEOFFSET(6)    NOT NULL,
    created_by  BIGINT               NULL,
    updated_at  DATETIMEOFFSET(6)    NOT NULL,
    updated_by  BIGINT               NULL,
    removed_at  DATETIMEOFFSET(6)    NULL,
    CONSTRAINT pk_roles PRIMARY KEY (id),
    CONSTRAINT uk_role_name UNIQUE (name)
);

CREATE TABLE accounts (
    id         BIGINT IDENTITY(1,1) NOT NULL,
    username   NVARCHAR(30)         NOT NULL,
    password   NVARCHAR(100)        NOT NULL,
    email      NVARCHAR(255)        NOT NULL,
    status     NVARCHAR(50)         NOT NULL,
    role_id    BIGINT               NOT NULL,
    created_at DATETIMEOFFSET(6)    NOT NULL,
    created_by BIGINT               NULL,
    updated_at DATETIMEOFFSET(6)   NOT NULL,
    updated_by BIGINT              NULL,
    CONSTRAINT pk_accounts PRIMARY KEY (id),
    CONSTRAINT uk_accounts_username UNIQUE (username),
    CONSTRAINT uk_accounts_email UNIQUE (email),
    CONSTRAINT fk_accounts_role FOREIGN KEY (role_id) REFERENCES roles (id)
);

CREATE TABLE customers (
    id         BIGINT IDENTITY(1,1) NOT NULL,
    name       NVARCHAR(100)        NOT NULL,
    email      NVARCHAR(255)        NOT NULL,
    phone      NVARCHAR(20)         NULL,
    account_id BIGINT               NOT NULL,
    created_at DATETIMEOFFSET(6)    NOT NULL,
    created_by BIGINT               NULL,
    updated_at DATETIMEOFFSET(6)    NOT NULL,
    updated_by BIGINT               NULL,
    removed_at DATETIMEOFFSET(6)    NULL,

    CONSTRAINT pk_customers PRIMARY KEY (id),
    CONSTRAINT uk_customers_email UNIQUE (email),
    CONSTRAINT fk_customers_account FOREIGN KEY (account_id) REFERENCES accounts (id)
);

-- SQL Server: UNIQUE constraint chỉ cho phép 1 giá trị NULL.
-- Dùng Filtered Unique Index để phone unique khi khác NULL và cho phép nhiều NULL.
CREATE UNIQUE INDEX uk_customers_phone
    ON customers (phone)
    WHERE phone IS NOT NULL;

CREATE UNIQUE INDEX uk_customers_account_id
    ON customers (account_id)
    WHERE account_id IS NOT NULL;

CREATE TABLE staffs (
    id            BIGINT IDENTITY(1,1) NOT NULL,
    name          NVARCHAR(100)        NOT NULL,
    email         NVARCHAR(255)        NOT NULL,
    phone         NVARCHAR(20)         NULL,
    gender        BIT                  NOT NULL,
    address       NVARCHAR(255)        NULL,
    hired_date    DATE                 NOT NULL,
    date_of_birth DATE                 NULL,
    status        NVARCHAR(50)         NOT NULL,
    account_id    BIGINT               NOT NULL,
    created_at    DATETIMEOFFSET(6)    NOT NULL,
    created_by    BIGINT               NULL,
    updated_at DATETIMEOFFSET(6)       NOT NULL,
    updated_by BIGINT                  NULL,
    removed_at    DATETIMEOFFSET(6)    NULL,

    CONSTRAINT pk_staffs PRIMARY KEY (id),
    CONSTRAINT uk_staffs_email UNIQUE (email),
    CONSTRAINT fk_staffs_account FOREIGN KEY (account_id) REFERENCES accounts (id)
);

CREATE UNIQUE INDEX uk_staffs_phone
    ON staffs (phone)
    WHERE phone IS NOT NULL;

CREATE UNIQUE INDEX uk_staffs_account_id
    ON staffs (account_id)
    WHERE account_id IS NOT NULL;
