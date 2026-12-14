
--liquibase formatted sql

--changeset iam:create-realm

CREATE TABLE realm
(
    realm_id     UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name         VARCHAR(150) NOT NULL,
    realm_key    VARCHAR(100) NOT NULL,
    description  VARCHAR(500),
    enabled      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_realm_realm_key
        UNIQUE (realm_key),

--    CONSTRAINT chk_realm_realm_key_format
--        CHECK (realm_key ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),

    CONSTRAINT chk_realm_name_not_blank
        CHECK (LENGTH(TRIM(name)) > 0),

    CONSTRAINT chk_realm_description_not_blank
        CHECK (
            description IS NULL
            OR LENGTH(TRIM(description)) > 0
        )
);

CREATE TRIGGER trg_realm_updated_at
BEFORE UPDATE ON Realm
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_realm_updated_at ON Realm;
--rollback DROP TABLE Realm;
