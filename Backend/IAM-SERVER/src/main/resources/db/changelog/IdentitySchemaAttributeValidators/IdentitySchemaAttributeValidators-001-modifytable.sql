
--liquibase formatted sql

--changeset iam:add-and-populate-validator-configuration-schema

-- 1. Add the JSONB column
ALTER TABLE identity_profile_validator
ADD COLUMN configuration_schema JSONB;


-- 2. Populate LENGTH validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "minimum",
            "label": "Minimum Length",
            "type": "INTEGER",
            "required": false,
            "description": "Minimum number of characters allowed"
        },
        {
            "name": "maximum",
            "label": "Maximum Length",
            "type": "INTEGER",
            "required": false,
            "description": "Maximum number of characters allowed"
        }
    ]
}'::jsonb
WHERE validator_key = 'LENGTH';


-- 3. Populate PATTERN validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "pattern",
            "label": "Regular Expression",
            "type": "TEXT",
            "required": true,
            "description": "Regular expression that the value must match"
        }
    ]
}'::jsonb
WHERE validator_key = 'PATTERN';


-- 4. Populate EMAIL validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": []
}'::jsonb
WHERE validator_key = 'EMAIL';


-- 5. Populate URI validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "allowedSchemes",
            "label": "Allowed URI Schemes",
            "type": "STRING_LIST",
            "required": false,
            "description": "URI schemes permitted by this validator, such as https and http"
        }
    ]
}'::jsonb
WHERE validator_key = 'URI';


-- 6. Populate OPTIONS validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "options",
            "label": "Allowed Options",
            "type": "STRING_LIST",
            "required": true,
            "description": "Values accepted by this attribute"
        },
        {
            "name": "caseSensitive",
            "label": "Case Sensitive",
            "type": "BOOLEAN",
            "required": false,
            "description": "Whether comparison distinguishes uppercase and lowercase"
        }
    ]
}'::jsonb
WHERE validator_key = 'OPTIONS';


-- 7. Populate INTEGER_RANGE validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "minimum",
            "label": "Minimum Value",
            "type": "INTEGER",
            "required": false,
            "description": "Smallest permitted integer"
        },
        {
            "name": "maximum",
            "label": "Maximum Value",
            "type": "INTEGER",
            "required": false,
            "description": "Largest permitted integer"
        }
    ]
}'::jsonb
WHERE validator_key = 'INTEGER_RANGE';


-- 8. Populate DECIMAL_RANGE validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "minimum",
            "label": "Minimum Value",
            "type": "DECIMAL",
            "required": false,
            "description": "Smallest permitted decimal value"
        },
        {
            "name": "maximum",
            "label": "Maximum Value",
            "type": "DECIMAL",
            "required": false,
            "description": "Largest permitted decimal value"
        }
    ]
}'::jsonb
WHERE validator_key = 'DECIMAL_RANGE';


-- 9. Populate DATE_RANGE validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "minimum",
            "label": "Earliest Date",
            "type": "DATE",
            "required": false,
            "description": "Earliest permitted date"
        },
        {
            "name": "maximum",
            "label": "Latest Date",
            "type": "DATE",
            "required": false,
            "description": "Latest permitted date"
        }
    ]
}'::jsonb
WHERE validator_key = 'DATE_RANGE';


-- 10. Populate DATETIME_RANGE validator
UPDATE identity_profile_validator
SET configuration_schema = '{
    "schemaVersion": 1,
    "fields": [
        {
            "name": "minimum",
            "label": "Earliest Date and Time",
            "type": "DATETIME",
            "required": false,
            "description": "Earliest permitted date and time"
        },
        {
            "name": "maximum",
            "label": "Latest Date and Time",
            "type": "DATETIME",
            "required": false,
            "description": "Latest permitted date and time"
        }
    ]
}'::jsonb
WHERE validator_key = 'DATETIME_RANGE';


-- 11. Make configuration_schema mandatory
ALTER TABLE identity_profile_validator
ALTER COLUMN configuration_schema SET NOT NULL;


-- 12. Ensure configuration_schema has the expected JSON structure
ALTER TABLE identity_profile_validator
ADD CONSTRAINT chk_identity_profile_validator_configuration_schema
CHECK (
    jsonb_typeof(configuration_schema) = 'object'
    AND jsonb_exists(configuration_schema, 'fields')
    AND jsonb_typeof(configuration_schema -> 'fields') = 'array'
);

--rollback ALTER TABLE identity_profile_validator DROP CONSTRAINT chk_identity_profile_validator_configuration_schema;
--rollback ALTER TABLE identity_profile_validator ALTER COLUMN configuration_schema DROP NOT NULL;
--rollback ALTER TABLE identity_profile_validator DROP COLUMN configuration_schema;
