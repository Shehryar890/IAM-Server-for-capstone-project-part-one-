package com.example.IAM_SERVER.Clients.Domain.Model.Entity;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidSecretTokenAuthMethodException;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;

import java.time.Instant;
import java.util.UUID;

public final class SecretTokenAuthMethod implements ClientAuthenticationMethod {

    private final UUID id;
    private final UUID clientAuthenticationId;
    private final SecretHash secretHash;
    private final Instant createdAt;
    private final Instant updatedAt;

    private SecretTokenAuthMethod(
            UUID id,
            UUID clientAuthenticationId,
            SecretHash secretHash,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.clientAuthenticationId =
                validateClientAuthenticationId(clientAuthenticationId);
        this.secretHash = validateSecretHash(secretHash);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static SecretTokenAuthMethod create(
            UUID clientAuthenticationId,
            SecretHash secretHash
    ) {
        return new SecretTokenAuthMethod(
                null,
                clientAuthenticationId,
                secretHash,
                null,
                null
        );
    }

    public static SecretTokenAuthMethod reconstitute(
            UUID id,
            UUID clientAuthenticationId,
            SecretHash secretHash,
            Instant createdAt,
            Instant updatedAt
    ) {
        if (id == null) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret token authentication ID cannot be null."
            );
        }

        if (createdAt == null) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret token creation timestamp cannot be null."
            );
        }

        if (updatedAt == null) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret token update timestamp cannot be null."
            );
        }

        return new SecretTokenAuthMethod(
                id,
                clientAuthenticationId,
                secretHash,
                createdAt,
                updatedAt
        );
    }

    private static UUID validateClientAuthenticationId(UUID id) {
        if (id == null) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Client authentication ID cannot be null."
            );
        }

        return id;
    }

    private static SecretHash validateSecretHash(SecretHash secretHash) {
        if (secretHash == null) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret hash cannot be null."
            );
        }

        return secretHash;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientAuthenticationId() {
        return clientAuthenticationId;
    }

    public SecretHash getSecretHash() {
        return secretHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}