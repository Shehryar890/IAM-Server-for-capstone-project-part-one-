--liquibase formatted sql

--changeset iam:add-identity-profile-attribute-definition-version

ALTER TABLE identity_profile_attribute_definition
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

ALTER TABLE identity_profile_attribute_definition
    ADD CONSTRAINT chk_identity_profile_attribute_definition_version
    CHECK (version >= 0);

--rollback ALTER TABLE identity_profile_attribute_definition
--rollback DROP CONSTRAINT chk_identity_profile_attribute_definition_version;
--rollback ALTER TABLE identity_profile_attribute_definition
--rollback DROP COLUMN version;
