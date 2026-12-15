package com.example.IAM_SERVER.Clients.Domain.Model.valueobjects;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidCertificatePemException;

public record CertificatePem(String value) {

    public CertificatePem {
        if (value == null || value.isBlank()) {
            throw new InvalidCertificatePemException(
                    "Certificate PEM cannot be null or blank"
            );
        }

        value = value.trim();

        if (!value.startsWith("-----BEGIN CERTIFICATE-----")
                || !value.endsWith("-----END CERTIFICATE-----")) {
            throw new InvalidCertificatePemException(
                    "Invalid PEM certificate format"
            );
        }
    }
}
