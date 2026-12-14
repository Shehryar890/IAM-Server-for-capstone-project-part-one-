
--liquibase formatted sql

--changeset iam:create-secret-token-auth-method

CREATE TABLE secret_token_auth_method
(
    id                       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_authentication_id UUID NOT NULL,
    secret_hash              VARCHAR(255) NOT NULL,
    created_at               TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at               TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_secret_token_auth_method_client_authentication
        FOREIGN KEY (client_authentication_id)
        REFERENCES privateclient_authentication(id)
        ON DELETE CASCADE,

    CONSTRAINT uq_secret_token_auth_method_client_authentication
        UNIQUE (client_authentication_id)
);

CREATE TRIGGER trg_secret_token_auth_method_updated_at
BEFORE UPDATE ON secret_token_auth_method
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_secret_token_auth_method_updated_at ON secret_token_auth_method;
--rollback DROP TABLE secret_token_auth_method;
