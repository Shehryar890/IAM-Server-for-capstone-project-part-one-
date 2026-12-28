
--liquibase formatted sql

--changeset iam:create-identity-profile-data-type

CREATE TABLE identity_profile_data_type
(
    data_type_id    UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    data_type_key   VARCHAR(30) NOT NULL,
    name            VARCHAR(100) NOT NULL,
    description     VARCHAR(500),
    enabled         BOOLEAN NOT NULL DEFAULT TRUE,

    created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_identity_profile_data_type_key
        UNIQUE (data_type_key),

    CONSTRAINT uk_identity_profile_data_type_name
        UNIQUE (name),

    CONSTRAINT chk_identity_profile_data_type_key_not_blank
        CHECK (LENGTH(TRIM(data_type_key)) > 0),

    CONSTRAINT chk_identity_profile_data_type_name_not_blank
        CHECK (LENGTH(TRIM(name)) > 0)
);

CREATE TRIGGER trg_identity_profile_data_type_updated_at
BEFORE UPDATE ON identity_profile_data_type
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_profile_data_type_updated_at ON identity_profile_data_type;
--rollback DROP TABLE identity_profile_data_type;

--changeset iam:insert-identity-profile-data-types

INSERT INTO identity_profile_data_type
    (data_type_key, name, description)
VALUES
    ('STRING', 'String', 'Text-based value'),
    ('INTEGER', 'Integer', 'Whole number value'),
    ('DECIMAL', 'Decimal', 'Decimal numeric value'),
    ('BOOLEAN', 'Boolean', 'True or false value'),
    ('DATE', 'Date', 'Calendar date value'),
    ('DATETIME', 'Date Time', 'Timezone-aware date and time value');

--rollback DELETE FROM identity_profile_data_type
--rollback WHERE data_type_key IN (
--rollback     'STRING', 'INTEGER', 'DECIMAL',
--rollback     'BOOLEAN', 'DATE', 'DATETIME'
--rollback );
