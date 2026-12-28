
--liquibase formatted sql

--changeset iam:create-identity-profile-attribute-validation

CREATE TABLE identity_profile_attribute_validation
(
    attribute_validation_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    attribute_definition_id UUID NOT NULL,
    validator_id            UUID NOT NULL,
    data_type_id            UUID NOT NULL,

    configuration           JSONB NOT NULL,

    created_at              TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_identity_profile_attribute_validation_attribute
        FOREIGN KEY (attribute_definition_id)
        REFERENCES identity_profile_attribute_definition (attribute_definition_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_attribute_validation_validator
        FOREIGN KEY (validator_id)
        REFERENCES identity_profile_validator (validator_id),

    CONSTRAINT fk_identity_profile_attribute_validation_compatibility
        FOREIGN KEY (validator_id, data_type_id)
        REFERENCES identity_profile_validator_data_type (validator_id, data_type_id),

    CONSTRAINT uk_identity_profile_attribute_validation_attribute_validator
        UNIQUE (attribute_definition_id, validator_id),

    CONSTRAINT chk_identity_profile_attribute_validation_configuration
        CHECK (jsonb_typeof(configuration) = 'object')
);

CREATE TRIGGER trg_identity_profile_attribute_validation_updated_at
BEFORE UPDATE ON identity_profile_attribute_validation
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_profile_attribute_validation_updated_at ON identity_profile_attribute_validation;
--rollback DROP TABLE identity_profile_attribute_validation;
