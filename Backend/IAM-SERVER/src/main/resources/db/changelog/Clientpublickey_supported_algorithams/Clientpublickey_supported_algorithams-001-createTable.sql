
--liquibase formatted sql

--changeset iam:007-create-client-public-key-supported-algorithms

CREATE TABLE client_public_key_supported_algorithms
(
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code        VARCHAR(20) NOT NULL,
    description VARCHAR(255) NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_oauth_supported_client_key_algorithm_code
        UNIQUE (code)
);
