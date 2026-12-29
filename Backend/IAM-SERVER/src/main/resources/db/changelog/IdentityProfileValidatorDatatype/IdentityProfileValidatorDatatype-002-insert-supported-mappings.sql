--liquibase formatted sql

--changeset iam:insert-missing-identity-profile-validator-data-types

INSERT INTO identity_profile_validator_data_type
    (validator_id, data_type_id)
SELECT
    v.validator_id,
    d.data_type_id
FROM (
    VALUES
        ('LENGTH', 'STRING'),
        ('PATTERN', 'STRING'),
        ('URI', 'STRING'),
        ('OPTIONS', 'STRING'),
        ('INTEGER_RANGE', 'INTEGER'),
        ('DECIMAL_RANGE', 'DECIMAL'),
        ('DATE_RANGE', 'DATE'),
        ('DATETIME_RANGE', 'DATETIME')
) AS m(validator_key, data_type_key)
INNER JOIN identity_profile_validator v
    ON v.validator_key = m.validator_key
INNER JOIN identity_profile_data_type d
    ON d.data_type_key = m.data_type_key
ON CONFLICT (validator_id, data_type_id) DO NOTHING;

--rollback DELETE FROM identity_profile_validator_data_type
--rollback WHERE (validator_id, data_type_id) IN (
--rollback     SELECT v.validator_id, d.data_type_id
--rollback     FROM identity_profile_validator v
--rollback     CROSS JOIN identity_profile_data_type d
--rollback     WHERE (v.validator_key, d.data_type_key) IN (
--rollback         ('LENGTH', 'STRING'),
--rollback         ('PATTERN', 'STRING'),
--rollback         ('URI', 'STRING'),
--rollback         ('OPTIONS', 'STRING'),
--rollback         ('INTEGER_RANGE', 'INTEGER'),
--rollback         ('DECIMAL_RANGE', 'DECIMAL'),
--rollback         ('DATE_RANGE', 'DATE'),
--rollback         ('DATETIME_RANGE', 'DATETIME')
--rollback     )
--rollback );
