--liquibase formatted sql

--changeset iam:create-client-permission

CREATE TABLE Client_Permission
(
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_id     UUID NOT NULL,
    permission_id UUID NOT NULL,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_client_permission_client
        FOREIGN KEY (client_id)
        REFERENCES Client(id)
        ON DELETE CASCADE,
        CONSTRAINT fk_client_permission_permission
        FOREIGN KEY (permission_id)
        REFERENCES Identity_Permission(id),
    CONSTRAINT uq_client_permission
        UNIQUE (client_id, permission_id)
);

--rollback DROP TABLE Client_Permission;