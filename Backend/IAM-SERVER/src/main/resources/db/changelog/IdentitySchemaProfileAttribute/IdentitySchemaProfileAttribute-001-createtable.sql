
--liquibase formatted sql

--changeset iam:create-identity-profile-attribute-definition

CREATE TABLE identity_profile_attribute_definition
(
    attribute_definition_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    schema_id       UUID NOT NULL,
    data_type_id    UUID NOT NULL,

    name            VARCHAR(100) NOT NULL,
    required        BOOLEAN NOT NULL DEFAULT FALSE,
    unique_value    BOOLEAN NOT NULL DEFAULT FALSE,
    editable_by     VARCHAR(20) NOT NULL,

    created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_identity_profile_attribute_definition_schema
        FOREIGN KEY (schema_id)
        REFERENCES realm_profile_schema (schema_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_attribute_definition_data_type
        FOREIGN KEY (data_type_id)
        REFERENCES identity_profile_data_type (data_type_id),

    CONSTRAINT uk_identity_profile_attribute_definition_schema_name
        UNIQUE (schema_id, name),

    CONSTRAINT chk_identity_profile_attribute_definition_name_not_blank
        CHECK (LENGTH(TRIM(name)) > 0),

    CONSTRAINT chk_identity_profile_attribute_definition_editable_by
        CHECK (editable_by IN ('ADMIN', 'USER', 'BOTH'))
);

CREATE TRIGGER trg_identity_profile_attribute_definition_updated_at
BEFORE UPDATE ON identity_profile_attribute_definition
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_profile_attribute_definition_updated_at ON identity_profile_attribute_definition;
--rollback DROP TABLE identity_profile_attribute_definition;
