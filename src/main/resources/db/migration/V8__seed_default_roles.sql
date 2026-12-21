-- =========================================================
-- V8: Seed default roles (ADMIN, CUSTOMER, STAFF)
-- Target DB: SQL Server
-- =========================================================

IF NOT EXISTS (SELECT 1 FROM roles WHERE name = N'ADMIN')
BEGIN
    INSERT INTO roles (name, description, created_at, updated_at)
    VALUES (N'ADMIN', N'System administrator with full access', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM roles WHERE name = N'CUSTOMER')
BEGIN
    INSERT INTO roles (name, description, created_at, updated_at)
    VALUES (N'CUSTOMER', N'Customer using parking services', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;

IF NOT EXISTS (SELECT 1 FROM roles WHERE name = N'STAFF')
BEGIN
    INSERT INTO roles (name, description, created_at, updated_at)
    VALUES (N'STAFF', N'Parking lot operational staff', SYSDATETIMEOFFSET(), SYSDATETIMEOFFSET());
END;
