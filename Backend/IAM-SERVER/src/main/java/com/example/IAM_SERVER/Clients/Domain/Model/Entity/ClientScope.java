package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidClientScopeException;

import java.time.Instant;
import java.util.UUID;

public final class ClientScope {

    private final UUID id;
    private final UUID clientId;
    private final UUID scopeId;
    private final Instant createdAt;

    private ClientScope(
            UUID id,
            UUID clientId,
            UUID scopeId,
            Instant createdAt
    ) {
        this.id = id;
        this.clientId = validateId(clientId, "Client ID");
        this.scopeId = validateId(scopeId, "OAuth scope ID");
        this.createdAt = createdAt;
    }

    // Create a new association before persistence
    public static ClientScope create(
            UUID clientId,
            UUID scopeId
    ) {
        return new ClientScope(
                null,
                clientId,
                scopeId,
                null
        );
    }

    // Reconstruct an existing association
    public static ClientScope reconstitute(
            UUID id,
            UUID clientId,
            UUID scopeId,
            Instant createdAt
    ) {
        if (id == null) {
            throw new InvalidClientScopeException(
                    "Client scope ID cannot be null."
            );
        }

        if (createdAt == null) {
            throw new InvalidClientScopeException(
                    "Client scope creation timestamp cannot be null."
            );
        }

        return new ClientScope(
                id,
                clientId,
                scopeId,
                createdAt
        );
    }

    // Validations
    private static UUID validateId(UUID id, String fieldName) {
        if (id == null) {
            throw new InvalidClientScopeException(
                    fieldName + " cannot be null."
            );
        }

        return id;
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public UUID getClientId() {
        return clientId;
    }

    public UUID getScopeId() {
        return scopeId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}