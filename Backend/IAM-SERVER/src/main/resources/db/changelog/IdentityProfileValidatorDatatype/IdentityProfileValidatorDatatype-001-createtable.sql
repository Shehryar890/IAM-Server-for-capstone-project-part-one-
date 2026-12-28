
--liquibase formatted sql

--changeset iam:create-identity-profile-validator-data-type

CREATE TABLE identity_profile_validator_data_type
(
    validator_id UUID NOT NULL,
    data_type_id UUID NOT NULL,

    CONSTRAINT pk_identity_profile_validator_data_type
        PRIMARY KEY (validator_id, data_type_id),

    CONSTRAINT fk_identity_profile_validator_data_type_validator
        FOREIGN KEY (validator_id)
        REFERENCES identity_profile_validator (validator_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_identity_profile_validator_data_type_data_type
        FOREIGN KEY (data_type_id)
        REFERENCES identity_profile_data_type (data_type_id)
        ON DELETE CASCADE
);

--rollback DROP TABLE identity_profile_validator_data_type;

--changeset iam:insert-identity-profile-validator-data-type

INSERT INTO identity_profile_validator_data_type
    (validator_id, data_type_id)

SELECT
    v.validator_id,
    d.data_type_id

FROM (
    VALUES
        ('EMAIL', 'STRING'),
        ('MIN_LENGTH', 'STRING'),
        ('MIN_LENGTH', 'INTEGER'),
        ('MAX_LENGTH', 'STRING'),
        ('MAX_LENGTH', 'INTEGER'),
        ('REGEX', 'STRING')
) AS m(validator_key, data_type_key)

INNER JOIN identity_profile_validator v
    ON v.validator_key = m.validator_key

INNER JOIN identity_profile_data_type d
    ON d.data_type_key = m.data_type_key;

--rollback DELETE FROM identity_profile_validator_data_type;
