
--liquibase formatted sql

--changeset iam:004-create-private-client-authentication-method

CREATE TABLE privateclient_authentication_method
(
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code        VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_oauth_client_auth_method_code
        UNIQUE (code)
);

CREATE TRIGGER trg_privateclient_authentication_method_updated_at
BEFORE UPDATE ON privateclient_authentication_method
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--changeset iam:005-insert-default-private-client-authentication-methods

INSERT INTO privateclient_authentication_method
    (id, code, description)
VALUES
    (
        gen_random_uuid(),
        'client_secret_basic',
        'Client authenticates using HTTP Basic authentication with a client secret'
    ),
    (
        gen_random_uuid(),
        'private_key_jwt',
        'Client authenticates using a JWT assertion signed with its private key'
    ),
    (
        gen_random_uuid(),
        'tls_client_auth',
        'Client authenticates using mutual TLS client certificate authentication'
    );

--rollback DELETE FROM privateclient_authentication_method;
--rollback DROP TRIGGER trg_privateclient_authentication_method_updated_at ON privateclient_authentication_method;
--rollback DROP TABLE privateclient_authentication_method;
