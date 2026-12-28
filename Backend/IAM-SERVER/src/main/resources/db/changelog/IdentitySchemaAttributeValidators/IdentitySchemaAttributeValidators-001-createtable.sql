
--liquibase formatted sql

--changeset iam:create-identity-profile-validator

CREATE TABLE identity_profile_validator
(
validator_id    UUID PRIMARY KEY DEFAULT gen_random_uuid(),

validator_key   VARCHAR(50) NOT NULL,
name            VARCHAR(100) NOT NULL,
description     VARCHAR(500),
enabled         BOOLEAN NOT NULL DEFAULT TRUE,

created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
updated_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

CONSTRAINT uk_identity_profile_validator_key
UNIQUE (validator_key),

CONSTRAINT uk_identity_profile_validator_name
UNIQUE (name),

CONSTRAINT chk_identity_profile_validator_key_not_blank
CHECK (LENGTH(TRIM(validator_key)) > 0),

CONSTRAINT chk_identity_profile_validator_name_not_blank
CHECK (LENGTH(TRIM(name)) > 0)
);

CREATE TRIGGER trg_identity_profile_validator_updated_at
BEFORE UPDATE ON identity_profile_validator
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_identity_profile_validator_updated_at ON identity_profile_validator;
--rollback DROP TABLE identity_profile_validator;

--changeset iam:insert-identity-profile-validators

INSERT INTO identity_profile_validator
(validator_key, name, description)
VALUES
('LENGTH', 'Length', 'Validates minimum and maximum text length'),
('PATTERN', 'Pattern', 'Validates values against a regular expression'),
('EMAIL', 'Email', 'Validates email address format'),
('URI', 'URI', 'Validates URI format and allowed schemes'),
('OPTIONS', 'Options', 'Restricts values to a predefined set of options'),
('INTEGER_RANGE', 'Integer Range', 'Validates minimum and maximum integer values'),
('DECIMAL_RANGE', 'Decimal Range', 'Validates minimum and maximum decimal values'),
('DATE_RANGE', 'Date Range', 'Validates minimum and maximum dates'),
('DATETIME_RANGE', 'Date Time Range', 'Validates minimum and maximum date-time values');

--rollback DELETE FROM identity_profile_validator
--rollback WHERE validator_key IN (
--rollback     'LENGTH', 'PATTERN', 'EMAIL', 'URI', 'OPTIONS',
--rollback     'INTEGER_RANGE', 'DECIMAL_RANGE',
--rollback     'DATE_RANGE', 'DATETIME_RANGE'
--rollback );
