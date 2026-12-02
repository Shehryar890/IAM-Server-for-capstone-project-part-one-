package com.example.IAM_SERVER.Clients.Domain.Model;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidTlsAuthMethodException;
import com.example.IAM_SERVER.Clients.Domain.Model.CertificateFingerprint;
import com.example.IAM_SERVER.Clients.Domain.Model.CertificatePem;

import java.time.Instant;
import java.util.UUID;

public final class TlsAuthMethod {

    private final UUID id;
    private final UUID clientAuthenticationId;
    private final CertificatePem certificatePem;
    private final CertificateFingerprint fingerprint;
    private final Instant createdAt;
    private final Instant updatedAt;

    private TlsAuthMethod(
            UUID id,
            UUID clientAuthenticationId,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.clientAuthenticationId = clientAuthenticationId;
        this.certificatePem = certificatePem;
        this.fingerprint = fingerprint;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static TlsAuthMethod create(
            UUID clientAuthenticationId,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint
    ) {
        if (clientAuthenticationId == null) {
            throw new InvalidTlsAuthMethodException(
                    "Client authentication ID cannot be null"
            );
        }

        if (certificatePem == null) {
            throw new InvalidTlsAuthMethodException(
                    "Certificate PEM cannot be null"
            );
        }

        if (fingerprint == null) {
            throw new InvalidTlsAuthMethodException(
                    "Certificate fingerprint cannot be null"
            );
        }

        return new TlsAuthMethod(
                null,
                clientAuthenticationId,
                certificatePem,
                fingerprint,
                null,
                null
        );
    }

    public static TlsAuthMethod reconstitute(
            UUID id,
            UUID clientAuthenticationId,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint,
            Instant createdAt,
            Instant updatedAt
    ) {
        if (id == null) {
            throw new InvalidTlsAuthMethodException(
                    "TLS authentication ID cannot be null"
            );
        }

        if (clientAuthenticationId == null) {
            throw new InvalidTlsAuthMethodException(
                    "Client authentication ID cannot be null"
            );
        }

        if (certificatePem == null) {
            throw new InvalidTlsAuthMethodException(
                    "Certificate PEM cannot be null"
            );
        }

        if (fingerprint == null) {
            throw new InvalidTlsAuthMethodException(
                    "Certificate fingerprint cannot be null"
            );
        }

        if (createdAt == null || updatedAt == null) {
            throw new InvalidTlsAuthMethodException(
                    "TLS authentication timestamps cannot be null"
            );
        }

        return new TlsAuthMethod(
                id,
                clientAuthenticationId,
                certificatePem,
                fingerprint,
                createdAt,
                updatedAt
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientAuthenticationId() {
        return clientAuthenticationId;
    }

    public CertificatePem getCertificatePem() {
        return certificatePem;
    }

    public CertificateFingerprint getFingerprint() {
        return fingerprint;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
