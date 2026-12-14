
--liquibase formatted sql

--changeset iam:008-create-iam-permission

CREATE TABLE Identity_Permission
(
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code        VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_iam_permission_code
        UNIQUE (code)
);

--changeset iam:009-insert-default-iam-permissions

INSERT INTO Identity_Permission (code, description)
VALUES
    ('IDENTITY_CREATE', 'Allows creation of new identities'),
    ('IDENTITY_READ', 'Allows reading identity information'),
    ('IDENTITY_UPDATE', 'Allows updating existing identities'),
    ('IDENTITY_READ_BY_TOKEN_ID', 'Allows retrieving identity information associated with a token ID');
