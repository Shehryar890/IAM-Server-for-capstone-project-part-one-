
--liquibase formatted sql

--changeset iam:create-identity-profile-attribute

CREATE TABLE identity_profile_attribute
(
    attribute_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    identity_id            UUID NOT NULL,
    attribute_definition_id UUID NOT NULL,

    attribute_value TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_identity_profile_attribute_identity
        FOREIGN KEY (identity_id)
        REFERENCES identity (identity_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_attribute_definition
        FOREIGN KEY (attribute_definition_id)
        REFERENCES identity_profile_attribute_definition
            (attribute_definition_id)
        ON DELETE CASCADE,

    CONSTRAINT uk_identity_profile_attribute_identity_definition
        UNIQUE (identity_id, attribute_definition_id)
);

CREATE TRIGGER trg_identity_profile_attribute_updated_at
BEFORE UPDATE ON identity_profile_attribute
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_profile_attribute_updated_at ON identity_profile_attribute;
--rollback DROP TABLE identity_profile_attribute;
