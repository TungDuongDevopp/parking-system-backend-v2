-- =========================================================
-- V9: Filtered Unique Indexes for soft-deleted tables
-- Target DB: SQL Server
-- =========================================================

-- Roles: chỉ unique name khi chưa bị xóa mềm (removed_at IS NULL)
ALTER TABLE roles DROP CONSTRAINT uk_role_name;

CREATE UNIQUE INDEX uk_role_name
    ON roles (name)
    WHERE removed_at IS NULL;

-- Accounts: xóa mềm bằng status = 'DELETED', chỉ unique username/email khi chưa bị xóa
ALTER TABLE accounts DROP CONSTRAINT uk_accounts_username;
ALTER TABLE accounts DROP CONSTRAINT uk_accounts_email;

CREATE UNIQUE INDEX uk_accounts_username
    ON accounts (username)
    WHERE status <> N'DELETED';

CREATE UNIQUE INDEX uk_accounts_email
    ON accounts (email)
    WHERE status <> N'DELETED';

-- Customers: chỉ unique email, phone, account_id khi chưa bị xóa mềm (removed_at IS NULL)
ALTER TABLE customers DROP CONSTRAINT uk_customers_email;
DROP INDEX uk_customers_phone ON customers;
DROP INDEX uk_customers_account_id ON customers;

CREATE UNIQUE INDEX uk_customers_email
    ON customers (email)
    WHERE removed_at IS NULL;

CREATE UNIQUE INDEX uk_customers_phone
    ON customers (phone)
    WHERE phone IS NOT NULL AND removed_at IS NULL;

CREATE UNIQUE INDEX uk_customers_account_id
    ON customers (account_id)
    WHERE removed_at IS NULL;

-- Staffs: chỉ unique email, phone, account_id khi chưa bị xóa mềm (removed_at IS NULL)
ALTER TABLE staffs DROP CONSTRAINT uk_staffs_email;
DROP INDEX uk_staffs_phone ON staffs;
DROP INDEX uk_staffs_account_id ON staffs;

CREATE UNIQUE INDEX uk_staffs_email
    ON staffs (email)
    WHERE removed_at IS NULL;

CREATE UNIQUE INDEX uk_staffs_phone
    ON staffs (phone)
    WHERE phone IS NOT NULL AND removed_at IS NULL;

CREATE UNIQUE INDEX uk_staffs_account_id
    ON staffs (account_id)
    WHERE removed_at IS NULL;

-- Parking Areas: chỉ unique parking_code khi chưa bị xóa mềm (removed_at IS NULL)
ALTER TABLE parking_areas DROP CONSTRAINT uk_parking_areas_parking_code;

CREATE UNIQUE INDEX uk_parking_areas_parking_code
    ON parking_areas (parking_code)
    WHERE removed_at IS NULL;

-- Parking Spots: chỉ unique (spot_code, parking_area_id) khi chưa bị xóa mềm (removed_at IS NULL)
ALTER TABLE parking_spots DROP CONSTRAINT uk_parking_spots_area_id_code;

CREATE UNIQUE INDEX uk_parking_spots_area_id_code
    ON parking_spots (spot_code, parking_area_id)
    WHERE removed_at IS NULL;
