--liquibase formatted sql

--changeset iam:create-identity

CREATE TABLE identity
(
    identity_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    realm_id    UUID NOT NULL,

    username    VARCHAR(150) NOT NULL,
    email       VARCHAR(254),

    enabled     BOOLEAN NOT NULL DEFAULT TRUE,

    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_identity_realm
        FOREIGN KEY (realm_id)
        REFERENCES realm (realm_id)
        ON DELETE CASCADE,

    CONSTRAINT uk_identity_realm_username
        UNIQUE (realm_id, username),

    CONSTRAINT uk_identity_id_realm
        UNIQUE (identity_id, realm_id),

    CONSTRAINT chk_identity_username_not_blank
        CHECK (LENGTH(TRIM(username)) > 0),

    CONSTRAINT chk_identity_email_not_blank
        CHECK (
            email IS NULL
            OR LENGTH(TRIM(email)) > 0
        )
);

CREATE TRIGGER trg_identity_updated_at
BEFORE UPDATE ON identity
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_updated_at ON identity;
--rollback DROP TABLE identity;