
--liquibase formatted sql

--changeset iam:create-client-public-key-authentication

CREATE TABLE ClientPublickey_Authentication
(
    id                       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_authentication_id UUID NOT NULL,
    key_id                   VARCHAR(100) NOT NULL,
    supported_algorithm_id   UUID NOT NULL,
    public_key               TEXT NOT NULL,
    created_at               TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at               TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_client_public_key_authentication
        FOREIGN KEY (client_authentication_id)
        REFERENCES PrivateClient_Authentication(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_client_public_key_algorithm
        FOREIGN KEY (supported_algorithm_id)
        REFERENCES client_public_key_supported_algorithms(id),

    CONSTRAINT uq_client_public_key_authentication
        UNIQUE (client_authentication_id)
);

CREATE TRIGGER trg_client_public_key_authentication_updated_at
BEFORE UPDATE ON ClientPublickey_Authentication
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_client_public_key_authentication_updated_at ON ClientPublickey_Authentication;
--rollback DROP TABLE ClientPublickey_Authentication;
