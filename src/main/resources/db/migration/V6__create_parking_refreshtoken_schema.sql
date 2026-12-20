CREATE TABLE refresh_tokens(
      id                     BIGINT IDENTITY(1,1) NOT NULL,
      token_hash             NVARCHAR(200)        NOT NULL,
      expires_at             DATETIMEOFFSET(6)    NOT NULL,
      removed_at             DATETIMEOFFSET(6)    NULL,
      device_info            NVARCHAR(500)        NULL,
      account_id             BIGINT               NOT NULL,
      CONSTRAINT pk_refresh_tokens PRIMARY KEY(id),
      CONSTRAINT fk_tokens_account FOREIGN KEY(account_id) REFERENCES accounts(id)
);
