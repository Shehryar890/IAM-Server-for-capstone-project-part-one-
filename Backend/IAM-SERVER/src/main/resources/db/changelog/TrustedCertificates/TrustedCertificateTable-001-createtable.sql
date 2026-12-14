
--liquibase formatted sql

--changeset iam:create-trusted-certificates

CREATE TABLE trusted_certificates
(
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name            VARCHAR(150) NOT NULL,
    certificate_pem TEXT NOT NULL,
    fingerprint     VARCHAR(64) NOT NULL,
    is_active       BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_trusted_certificates_fingerprint
        UNIQUE (fingerprint),

    CONSTRAINT chk_trusted_certificates_fingerprint_format
        CHECK (fingerprint ~ '^[A-Fa-f0-9]{64}$')
);

CREATE TRIGGER trg_trusted_certificates_updated_at
BEFORE UPDATE ON trusted_certificates
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

--rollback DROP TRIGGER trg_trusted_certificates_updated_at ON trusted_certificates;
--rollback DROP TABLE trusted_certificates;
