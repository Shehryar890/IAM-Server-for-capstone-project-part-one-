package com.example.IAM_SERVER.Clients.Domain.Model.Entity;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientType;

import java.time.Instant;
import java.util.UUID;

public class Client {

    // Identity
    private final UUID id;
    private final UUID realmId;

    // Client properties
    private String clientId;
    private String name;
    private ClientType clientType;

    // Timestamps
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

        if (realmId == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Realm ID cannot be null."
            );
        }

        this.id = id;
        this.realmId = realmId;

        setClientId(clientId);
        setName(name);
        setClientType(clientType);

        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Factory method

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

    // Reconstitution

    public static Client reconstitute(
            UUID id,
            UUID realmId,
            String clientId,
            String name,
            ClientType clientType,
            Instant createdAt,
            Instant updatedAt
    ) {

        if (id == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client ID cannot be null."
            );
        }

        if (createdAt == null || updatedAt == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client timestamps cannot be null."
            );
        }

        return new Client(
                id,
                realmId,
                clientId,
                name,
                clientType,
                createdAt,
                updatedAt
        );
    }

    // Business behavior

    public void rename(String name) {
        setName(name);
    }

    public void changeClientType(ClientType clientType) {
        setClientType(clientType);
    }

    // Private validations

    private void setClientId(String clientId) {

        if (clientId == null || clientId.isBlank()) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client ID cannot be empty."
            );
        }

        if (clientId.length() > 100) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client ID cannot exceed 100 characters."
            );
        }

        this.clientId = clientId;
    }

    private void setName(String name) {

        if (name == null || name.isBlank()) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client name cannot be empty."
            );
        }

        if (name.length() > 150) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client name cannot exceed 150 characters."
            );
        }

        this.name = name;
    }

    private void setClientType(ClientType clientType) {

        if (clientType == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client type cannot be null."
            );
        }

        this.clientType = clientType;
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