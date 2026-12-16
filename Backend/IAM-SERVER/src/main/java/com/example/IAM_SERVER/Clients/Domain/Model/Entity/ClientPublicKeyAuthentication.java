package com.example.IAM_SERVER.Clients.Domain.Model.Entity;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;

import java.util.UUID;

public final class ClientPublicKeyAuthentication implements ClientAuthenticationMethod {

    // Properties
    private final String keyId;
    private final UUID clientAuthenticationId;
    private final UUID supportedAlgorithmId;
    private final ClientPublicKey publicKey;

    private ClientPublicKeyAuthentication(
            String keyId,
            UUID clientAuthenticationId,
            UUID supportedAlgorithmId,
            ClientPublicKey publicKey
    ) {
        this.keyId = validateKeyId(keyId);
        this.clientAuthenticationId = validateClientAuthenticationId(clientAuthenticationId);
        this.supportedAlgorithmId = validateSupportedAlgorithmId(supportedAlgorithmId);
        this.publicKey = validatePublicKey(publicKey);
    }

    // Factory method
    public static ClientPublicKeyAuthentication create(
            UUID clientAuthenticationId,
            String keyId,
            UUID supportedAlgorithmId,
            ClientPublicKey publicKey
    ) {
        return new ClientPublicKeyAuthentication(
                keyId,
                clientAuthenticationId,
                supportedAlgorithmId,
                publicKey
        );
    }

    // Reconstitution
    public static ClientPublicKeyAuthentication reconstitute(
            String keyId,
            UUID clientAuthenticationId,
            UUID supportedAlgorithmId,
            ClientPublicKey publicKey
    ) {
        return new ClientPublicKeyAuthentication(
                keyId,
                clientAuthenticationId,
                supportedAlgorithmId,
                publicKey
        );
    }

    // Private validations

    private static String validateKeyId(String keyId) {

        if (keyId == null || keyId.isBlank()) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Key ID cannot be empty."
            );
        }

        String normalizedKeyId = keyId.trim();

        if (normalizedKeyId.length() > 100) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Key ID cannot exceed 100 characters."
            );
        }

        return normalizedKeyId;
    }

    private static UUID validateClientAuthenticationId(
            UUID clientAuthenticationId
    ) {

        if (clientAuthenticationId == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client authentication ID cannot be null."
            );
        }

        return clientAuthenticationId;
    }

    private static UUID validateSupportedAlgorithmId(
            UUID supportedAlgorithmId
    ) {

        if (supportedAlgorithmId == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Supported algorithm ID cannot be null."
            );
        }

        return supportedAlgorithmId;
    }

    private static ClientPublicKey validatePublicKey(
            ClientPublicKey publicKey
    ) {

        if (publicKey == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Public key cannot be null."
            );
        }

        return publicKey;
    }

    // Getters

    public String getKeyId() {
        return keyId;
    }

    public UUID getClientAuthenticationId() {
        return clientAuthenticationId;
    }

    public UUID getSupportedAlgorithmId() {
        return supportedAlgorithmId;
    }

    public ClientPublicKey getPublicKey() {
        return publicKey;
    }
}