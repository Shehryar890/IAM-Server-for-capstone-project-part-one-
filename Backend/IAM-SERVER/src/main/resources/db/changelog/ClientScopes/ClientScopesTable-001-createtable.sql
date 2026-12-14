
--liquibase formatted sql

--changeset iam:create-client-scope

CREATE TABLE client_scope
(
    id         UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_id  UUID NOT NULL,
    scope_id   UUID NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_client_scope_client
        FOREIGN KEY (client_id)
        REFERENCES client(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_client_scope_scope
        FOREIGN KEY (scope_id)
        REFERENCES oauth_scope(id),

    CONSTRAINT uq_client_scope
        UNIQUE (client_id, scope_id)
);

--rollback DROP TABLE client_scope;
