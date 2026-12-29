
--liquibase formatted sql

--changeset iam:drop-identity-profile-attribute-validation

DROP TABLE identity_profile_attribute_validation;

--changeset iam:drop-identity-profile-validator-data-type

DROP TABLE identity_profile_validator_data_type;

--changeset iam:drop-identity-profile-validator

DROP TABLE identity_profile_validator;
