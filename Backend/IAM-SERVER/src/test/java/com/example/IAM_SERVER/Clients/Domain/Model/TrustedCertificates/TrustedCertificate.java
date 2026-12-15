package com.example.IAM_SERVER.Clients.Domain.Model.TrustedCertificates;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidTrustedCertificateException;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.CertificateFingerprint;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.CertificatePem;

import java.time.Instant;
import java.util.UUID;

public final class TrustedCertificate {

    private final UUID id;
    private final String name;
    private final CertificatePem certificatePem;
    private final CertificateFingerprint fingerprint;
    private boolean active;
    private final Instant createdAt;
    private final Instant updatedAt;

    private TrustedCertificate(
            UUID id,
            String name,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint,
            boolean active,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.certificatePem = certificatePem;
        this.fingerprint = fingerprint;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static TrustedCertificate create(
            String name,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint
    ) {
        validateName(name);

        if (certificatePem == null) {
            throw new InvalidTrustedCertificateException(
                    "Certificate PEM cannot be null"
            );
        }

        if (fingerprint == null) {
            throw new InvalidTrustedCertificateException(
                    "Certificate fingerprint cannot be null"
            );
        }

        return new TrustedCertificate(
                null,
                name,
                certificatePem,
                fingerprint,
                true,
                null,
                null
        );
    }

    public static TrustedCertificate reconstitute(
            UUID id,
            String name,
            CertificatePem certificatePem,
            CertificateFingerprint fingerprint,
            boolean active,
            Instant createdAt,
            Instant updatedAt
    ) {
        if (id == null) {
            throw new InvalidTrustedCertificateException(
                    "Trusted certificate ID cannot be null"
            );
        }

        validateName(name);

        if (certificatePem == null) {
            throw new InvalidTrustedCertificateException(
                    "Certificate PEM cannot be null"
            );
        }

        if (fingerprint == null) {
            throw new InvalidTrustedCertificateException(
                    "Certificate fingerprint cannot be null"
            );
        }

        if (createdAt == null || updatedAt == null) {
            throw new InvalidTrustedCertificateException(
                    "Trusted certificate timestamps cannot be null"
            );
        }

        return new TrustedCertificate(
                id,
                name,
                certificatePem,
                fingerprint,
                active,
                createdAt,
                updatedAt
        );
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidTrustedCertificateException(
                    "Trusted certificate name cannot be null or blank"
            );
        }

        if (name.trim().length() > 150) {
            throw new InvalidTrustedCertificateException(
                    "Trusted certificate name cannot exceed 150 characters"
            );
        }
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CertificatePem getCertificatePem() {
        return certificatePem;
    }

    public CertificateFingerprint getFingerprint() {
        return fingerprint;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
