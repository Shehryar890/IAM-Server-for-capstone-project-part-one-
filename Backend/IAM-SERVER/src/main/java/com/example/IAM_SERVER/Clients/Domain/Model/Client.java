
package com.example.IAM_SERVER.Clients.Domain.Model;


import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Client {

    private final UUID id;
    private final UUID realmId;

    private String clientId;
    private String name;
    private ClientType clientType;

    private final Instant createdAt;
    private final Instant updatedAt;

    private Client(
            UUID id,
            UUID realmId,
            String clientId,
            String name,
            ClientType clientType,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.realmId = Objects.requireNonNull(realmId, "Realm ID cannot be null");

        setClientId(clientId);
        setName(name);
        setClientType(clientType);

        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Create a new client before persistence
    public static Client create(
            UUID realmId,
            String clientId,
            String name,
            ClientType clientType
    ) {
        return new Client(
                null,
                realmId,
                clientId,
                name,
                clientType,
                null,
                null
        );
    }

    // Reconstruct an existing client from persistence
    public static Client reconstitute(
            UUID id,
            UUID realmId,
            String clientId,
            String name,
            ClientType clientType,
            Instant createdAt,
            Instant updatedAt
    ) {
        return new Client(
                Objects.requireNonNull(id, "Client ID cannot be null"),
                realmId,
                clientId,
                name,
                clientType,
                Objects.requireNonNull(createdAt, "Created time cannot be null"),
                Objects.requireNonNull(updatedAt, "Updated time cannot be null")
        );
    }

    // Business behavior

    public void rename(String name) {
        setName(name);
    }

    public void changeClientType(ClientType clientType) {
        setClientType(clientType);
    }

    private void setClientId(String clientId) {
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Client ID cannot be empty");
        }

        if (clientId.length() > 100) {
            throw new IllegalArgumentException("Client ID cannot exceed 100 characters");
        }

        this.clientId = clientId;
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Client name cannot be empty");
        }

        if (name.length() > 150) {
            throw new IllegalArgumentException("Client name cannot exceed 150 characters");
        }

        this.name = name;
    }

    private void setClientType(ClientType clientType) {
        this.clientType = Objects.requireNonNull(
                clientType,
                "Client type cannot be null"
        );
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public UUID getRealmId() {
        return realmId;
    }

    public String getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    public ClientType getClientType() {
        return clientType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
