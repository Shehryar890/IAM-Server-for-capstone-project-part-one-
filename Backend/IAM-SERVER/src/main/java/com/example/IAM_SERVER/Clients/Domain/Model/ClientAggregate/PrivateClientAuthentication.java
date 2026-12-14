package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidPrivateClientAuthenticationException;

import java.time.Instant;
import java.util.UUID;

public final class PrivateClientAuthentication {

    private final UUID id;
    private final UUID clientId;
    private final UUID authenticationMethodId;
    private final Instant createdAt;

    private PrivateClientAuthentication(
            UUID id,
            UUID clientId,
            UUID authenticationMethodId,
            Instant createdAt
    ) {
        this.id = id;
        this.clientId = validateId(clientId, "Client ID");
        this.authenticationMethodId =
                validateId(authenticationMethodId, "Authentication method ID");
        this.createdAt = createdAt;
    }

    // Create a new, not-yet-persisted configuration.
    public static PrivateClientAuthentication create(
            UUID clientId,
            UUID authenticationMethodId
    ) {
        return new PrivateClientAuthentication(
                null,
                clientId,
                authenticationMethodId,
                null
        );
    }

    // Reconstruct an existing configuration from persistence.
    public static PrivateClientAuthentication reconstitute(
            UUID id,
            UUID clientId,
            UUID authenticationMethodId,
            Instant createdAt
    ) {
        if (id == null) {
            throw new InvalidPrivateClientAuthenticationException(
                    "Private client authentication ID cannot be null."
            );
        }

        if (createdAt == null) {
            throw new InvalidPrivateClientAuthenticationException(
                    "Creation timestamp cannot be null."
            );
        }

        return new PrivateClientAuthentication(
                id,
                clientId,
                authenticationMethodId,
                createdAt
        );
    }

    private static UUID validateId(UUID id, String fieldName) {
        if (id == null) {
            throw new InvalidPrivateClientAuthenticationException(
                    fieldName + " cannot be null."
            );
        }

        return id;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientId() {
        return clientId;
    }

    public UUID getAuthenticationMethodId() {
        return authenticationMethodId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
