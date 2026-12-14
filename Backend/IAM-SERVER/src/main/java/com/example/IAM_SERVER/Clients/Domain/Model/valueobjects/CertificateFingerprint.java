package com.example.IAM_SERVER.Clients.Domain.Model.valueobjects;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidCertificateFingerprintException;

import java.util.Locale;

public record CertificateFingerprint(String value) {

    public CertificateFingerprint {
        if (value == null || value.isBlank()) {
            throw new InvalidCertificateFingerprintException(
                    "Certificate fingerprint cannot be null or blank"
            );
        }

        value = value.trim().toLowerCase(Locale.ROOT);

        if (!value.matches("[0-9a-f]{64}")) {
            throw new InvalidCertificateFingerprintException(
                    "Certificate fingerprint must be a SHA-256 hexadecimal value"
            );
        }
    }
}
