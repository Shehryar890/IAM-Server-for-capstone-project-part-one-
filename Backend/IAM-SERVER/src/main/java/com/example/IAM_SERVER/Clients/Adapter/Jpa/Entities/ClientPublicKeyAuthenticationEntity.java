package com.example.IAM_SERVER.Clients.Adapter.Jpa.Entities;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;

import java.time.Instant;
import java.util.UUID;

public class ClientPublicKeyAuthentication {

    private final UUID id;
    private final UUID clientAuthenticationId;

    private String keyId;
    private UUID supportedAlgorithmId;
    private String publicKey;

    private final Instant createdAt;
    private final Instant updatedAt;

    private ClientPublicKeyAuthentication(
            UUID id,
            UUID clientAuthenticationId,
            String keyId,
            UUID supportedAlgorithmId,
            String publicKey,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.clientAuthenticationId = validateClientAuthenticationId(clientAuthenticationId);

        setKeyId(keyId);
        setSupportedAlgorithmId(supportedAlgorithmId);
        setPublicKey(publicKey);

        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Creates a new public-key authentication configuration
    public static ClientPublicKeyAuthentication create(
            UUID clientAuthenticationId,
            String keyId,
            UUID supportedAlgorithmId,
            String publicKey
    ) {
        return new ClientPublicKeyAuthentication(
                null,
                clientAuthenticationId,
                keyId,
                supportedAlgorithmId,
                publicKey,
                null,
                null
        );
    }

    // Reconstructs an existing configuration from persistence
    public static ClientPublicKeyAuthentication reconstitute(
            UUID id,
            UUID clientAuthenticationId,
            String keyId,
            UUID supportedAlgorithmId,
            String publicKey,
            Instant createdAt,
            Instant updatedAt
    ) {
        if (id == null) {
            throw new ClientDomainException("Public key authentication ID cannot be null");
        }

        if (createdAt == null || updatedAt == null) {
            throw new ClientDomainException("Creation and update timestamps cannot be null");
        }

        return new ClientPublicKeyAuthentication(
                id,
                clientAuthenticationId,
                keyId,
                supportedAlgorithmId,
                publicKey,
                createdAt,
                updatedAt
        );
    }

    // Changes the registered key identifier
    public void changeKeyId(String keyId) {
        setKeyId(keyId);
    }

    // Changes the supported signing algorithm
    public void changeSupportedAlgorithm(UUID supportedAlgorithmId) {
        setSupportedAlgorithmId(supportedAlgorithmId);
    }

    // Replaces the registered public key
    public void changePublicKey(String publicKey) {
        setPublicKey(publicKey);
    }

    private UUID validateClientAuthenticationId(UUID clientAuthenticationId) {
        if (clientAuthenticationId == null) {
            throw new ClientDomainException(
                    "Client authentication ID cannot be null"
            );
        }

        return clientAuthenticationId;
    }

    private void setKeyId(String keyId) {
        if (keyId == null || keyId.isBlank()) {
            throw new ClientDomainException("Key ID cannot be empty");
        }

        if (keyId.length() > 100) {
            throw new ClientDomainException("Key ID cannot exceed 100 characters");
        }

        this.keyId = keyId;
    }

    private void setSupportedAlgorithmId(UUID supportedAlgorithmId) {
        if (supportedAlgorithmId == null) {
            throw new ClientDomainException(
                    "Supported algorithm ID cannot be null"
            );
        }

        this.supportedAlgorithmId = supportedAlgorithmId;
    }

    private void setPublicKey(String publicKey) {
        if (publicKey == null || publicKey.isBlank()) {
            throw new ClientDomainException("Public key cannot be empty");
        }

        this.publicKey = publicKey;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientAuthenticationId() {
        return clientAuthenticationId;
    }

    public String getKeyId() {
        return keyId;
    }

    public UUID getSupportedAlgorithmId() {
        return supportedAlgorithmId;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
