--liquibase formatted sql

--changeset iam:create-private-client-authentication
CREATE TABLE privateclient_authentication
(
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_id       UUID NOT NULL,
    auth_method_id  UUID NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_pca_client_id
        FOREIGN KEY (client_id)
        REFERENCES Client(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_pca_auth_method_id
        FOREIGN KEY (auth_method_id)
        REFERENCES privateclient_authentication_method(id),

    CONSTRAINT uq_pca_client_id
        UNIQUE (client_id)
);

--rollback DROP TABLE privateclient_authentication;