
--liquibase formatted sql


-- =========================================================
-- 1. Allow composite FK to reference schema_id + realm_id
-- =========================================================

--changeset iam:add-unique-schema-realm-key

ALTER TABLE realm_profile_schema
ADD CONSTRAINT uk_realm_profile_schema_id_realm
    UNIQUE (schema_id, realm_id);

--rollback ALTER TABLE realm_profile_schema DROP CONSTRAINT uk_realm_profile_schema_id_realm;


-- =========================================================
-- 2. Allow composite FK to reference definition_id + schema_id
-- =========================================================

--changeset iam:add-unique-definition-schema-key

ALTER TABLE identity_profile_attribute_definition
ADD CONSTRAINT uk_identity_profile_attribute_definition_id_schema
    UNIQUE (attribute_definition_id, schema_id);

--rollback ALTER TABLE identity_profile_attribute_definition DROP CONSTRAINT uk_identity_profile_attribute_definition_id_schema;


-- =========================================================
-- 3. Create uniqueness registry
-- =========================================================

--changeset iam:create-identity-profile-unique-value

CREATE TABLE identity_profile_unique_value
(
    unique_value_id UUID NOT NULL DEFAULT gen_random_uuid(),

    realm_id UUID NOT NULL,
    schema_id UUID NOT NULL,

    identity_id UUID NOT NULL,
    attribute_definition_id UUID NOT NULL,

    normalized_value TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_identity_profile_unique_value
        PRIMARY KEY (unique_value_id),

    CONSTRAINT uq_identity_profile_unique_value_identity_definition
        UNIQUE (identity_id, attribute_definition_id),

    CONSTRAINT uq_identity_profile_unique_value_realm_definition_value
        UNIQUE (realm_id, attribute_definition_id, normalized_value),

    CONSTRAINT fk_identity_profile_unique_value_identity
        FOREIGN KEY (identity_id, realm_id)
        REFERENCES identity (identity_id, realm_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_unique_value_schema
        FOREIGN KEY (schema_id, realm_id)
        REFERENCES realm_profile_schema (schema_id, realm_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_unique_value_definition
        FOREIGN KEY (attribute_definition_id, schema_id)
        REFERENCES identity_profile_attribute_definition
            (attribute_definition_id, schema_id)
        ON DELETE CASCADE,

    CONSTRAINT chk_identity_profile_unique_value_not_blank
        CHECK (LENGTH(TRIM(normalized_value)) > 0)
);

--rollback DROP TABLE identity_profile_unique_value;
