
--liquibase formatted sql

--changeset iam:create-realm-profile-schema

CREATE TABLE realm_profile_schema
(
schema_id    UUID PRIMARY KEY DEFAULT gen_random_uuid(),
realm_id     UUID NOT NULL,

version      INTEGER NOT NULL DEFAULT 1,

created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
updated_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

CONSTRAINT uk_realm_profile_schema_realm_id
UNIQUE (realm_id),

CONSTRAINT fk_realm_profile_schema_realm
FOREIGN KEY (realm_id)
REFERENCES realm (realm_id)
ON DELETE CASCADE,

CONSTRAINT chk_realm_profile_schema_version
CHECK (version >= 1)
);

CREATE TRIGGER trg_realm_profile_schema_updated_at
BEFORE UPDATE ON realm_profile_schema
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_realm_profile_schema_updated_at ON realm_profile_schema;
--rollback DROP TABLE realm_profile_schema;
