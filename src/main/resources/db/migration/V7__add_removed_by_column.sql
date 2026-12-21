-- Add removed_by to SoftDeletable tables
ALTER TABLE roles ADD removed_by BIGINT NULL;
ALTER TABLE customers ADD removed_by BIGINT NULL;
ALTER TABLE staffs ADD removed_by BIGINT NULL;
ALTER TABLE parking_areas ADD removed_by BIGINT NULL;
ALTER TABLE parking_spots ADD removed_by BIGINT NULL;
ALTER TABLE quotations ADD removed_by BIGINT NULL;
ALTER TABLE refresh_tokens ADD removed_by BIGINT NULL;

-- Fix missing BaseEntity audit columns
ALTER TABLE ocr_results ADD created_by BIGINT NULL;
ALTER TABLE parking_session_images ADD created_by BIGINT NULL;
ALTER TABLE refresh_tokens
    ADD created_at DATETIMEOFFSET(6) NOT NULL CONSTRAINT df_refresh_tokens_created_at DEFAULT SYSDATETIMEOFFSET(),
        created_by BIGINT NULL;
