--liquibase formatted sql

--changeset iam:008-insert-client-public-key-supported-algorithms

INSERT INTO client_public_key_supported_algorithms
    (code, description)
VALUES
    ('RS256', 'RSA PKCS1 v1.5 signature with SHA-256'),
    ('RS384', 'RSA PKCS1 v1.5 signature with SHA-384'),
    ('RS512', 'RSA PKCS1 v1.5 signature with SHA-512'),
    ('PS256', 'RSA-PSS signature with SHA-256'),
    ('PS384', 'RSA-PSS signature with SHA-384'),
    ('PS512', 'RSA-PSS signature with SHA-512');