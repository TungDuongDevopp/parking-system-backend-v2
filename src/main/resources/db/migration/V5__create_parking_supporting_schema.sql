-- =========================================================
-- V5: Supporting (stored_files, feedbacks, feedback_attachments)
-- Target DB: SQL Server
-- =========================================================

CREATE TABLE stored_files (
     id                     BIGINT IDENTITY(1,1) NOT NULL,
     original_file_name     NVARCHAR(255)        NOT NULL,
     storage_key            NVARCHAR(500)        NOT NULL,
     content_type           NVARCHAR(100)        NOT NULL,
     file_size              BIGINT               NOT NULL,
     created_by             BIGINT               NULL,
     created_at             DATETIMEOFFSET(6)    NOT NULL,
     CONSTRAINT pk_stored_files PRIMARY KEY (id),
     CONSTRAINT chk_stored_files_size CHECK ( file_size > 0),
     CONSTRAINT uk_stored_files_key UNIQUE(storage_key)
);

CREATE TABLE feedbacks(
     id                     BIGINT IDENTITY(1,1) NOT NULL,
     type                   NVARCHAR(50)         NOT NULL,
     subject                NVARCHAR(255)        NOT NULL,
     content                NVARCHAR(MAX)        NOT NULL,
     priority               NVARCHAR(50)         NOT NULL,
     rating                 INT                  NULL,
     status                 NVARCHAR(50)         NOT NULL,
     response               NVARCHAR(MAX)        NULL,
     processed_at           DATETIMEOFFSET(6)    NULL,
     posted_by              BIGINT               NOT NULL,
     resolved_by            BIGINT               NULL,
     created_at             DATETIMEOFFSET(6)    NOT NULL,
     created_by             BIGINT               NULL,
     updated_at             DATETIMEOFFSET(6)    NOT NULL,
     updated_by             BIGINT               NULL,
     CONSTRAINT pk_feedbacks PRIMARY KEY (id),
     CONSTRAINT fk_feedbacks_cus FOREIGN KEY (posted_by) REFERENCES customers(id),
     CONSTRAINT fk_feedbacks_staff FOREIGN KEY (resolved_by) REFERENCES staffs(id),
     CONSTRAINT chk_feedbacks_rating CHECK ( rating > 0 AND rating <=5)

);

CREATE TABLE feedback_attachments(
     id                     BIGINT IDENTITY(1,1) NOT NULL,
     feedback_id            BIGINT               NOT NULL,
     stored_file_id         BIGINT               NOT NULL,
     created_at             DATETIMEOFFSET(6)    NOT NULL,
     created_by             BIGINT               NULL,
     CONSTRAINT pk_feedback_attachments PRIMARY KEY (id),
     CONSTRAINT fk_attachments_feedback FOREIGN KEY(feedback_id) REFERENCES feedbacks(id),
     CONSTRAINT fk_attachments_store FOREIGN KEY (stored_file_id) REFERENCES stored_files(id),
     CONSTRAINT uk_feedback_attachments_file UNIQUE (stored_file_id)
);

ALTER TABLE accounts
    ADD avatar_file_id BIGINT NULL,
    CONSTRAINT fk_accounts_file FOREIGN KEY (avatar_file_id) REFERENCES stored_files (id);
GO

CREATE UNIQUE INDEX uk_accounts_file_id
    ON accounts (avatar_file_id)
    WHERE avatar_file_id IS NOT NULL;

ALTER TABLE parking_session_images
    ADD stored_file_id BIGINT NOT NULL,
    CONSTRAINT fk_session_images_file FOREIGN KEY (stored_file_id) REFERENCES stored_files (id),
    CONSTRAINT uk_session_images_file_id UNIQUE (stored_file_id);

ALTER TABLE payment_transactions
    ADD created_by BIGINT NULL;
