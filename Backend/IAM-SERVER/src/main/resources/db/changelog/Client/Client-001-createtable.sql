
--liquibase formatted sql

--changeset iam:create-client

CREATE TABLE Client
(
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    realm_id    UUID NOT NULL,
    client_id   VARCHAR(100) NOT NULL,
    name        VARCHAR(150) NOT NULL,
    client_type VARCHAR(20) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_client_realm
        FOREIGN KEY (realm_id)
        REFERENCES realm(realm_id)
        ON DELETE CASCADE,

    CONSTRAINT uq_client_realm_client_id
        UNIQUE (realm_id, client_id),

    CONSTRAINT chk_client_type
        CHECK (client_type IN ('PUBLIC', 'PRIVATE')),

    CONSTRAINT chk_client_id_not_blank
        CHECK (LENGTH(TRIM(client_id)) > 0),

    CONSTRAINT chk_client_name_not_blank
        CHECK (LENGTH(TRIM(name)) > 0)
);

CREATE TRIGGER trg_client_updated_at
BEFORE UPDATE ON Client
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_client_updated_at ON Client;
--rollback DROP TABLE Client;
