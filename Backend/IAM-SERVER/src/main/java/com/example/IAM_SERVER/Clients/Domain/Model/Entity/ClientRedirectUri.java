package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;

import java.time.Instant;
import java.util.UUID;

public final class ClientRedirectUri {

    private final UUID id;
    private final UUID clientId;
    private final RedirectUri redirectUri;
    private final Instant createdAt;
    private final Instant updatedAt;

    private ClientRedirectUri(
            UUID id,
            UUID clientId,
            RedirectUri redirectUri,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.clientId = validateClientId(clientId);
        this.redirectUri = validateRedirectUri(redirectUri);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Creates a new client redirect URI.
    public static ClientRedirectUri create(
            UUID clientId,
            RedirectUri redirectUri
    ) {
        return new ClientRedirectUri(
                null,
                clientId,
                redirectUri,
                null,
                null
        );
    }

    // Reconstructs an existing client redirect URI from persistence.
    public static ClientRedirectUri reconstitute(
            UUID id,
            UUID clientId,
            RedirectUri redirectUri,
            Instant createdAt,
            Instant updatedAt
    ) {

        if (id == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client redirect URI ID cannot be null."
            );
        }

        if (createdAt == null || updatedAt == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Creation and update timestamps cannot be null."
            );
        }

        return new ClientRedirectUri(
                id,
                clientId,
                redirectUri,
                createdAt,
                updatedAt
        );
    }

    // Validates the associated client ID.
    private UUID validateClientId(UUID clientId) {

        if (clientId == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client ID cannot be null."
            );
        }

        return clientId;
    }

    // Validates the redirect URI value object.
    private RedirectUri validateRedirectUri(RedirectUri redirectUri) {

        if (redirectUri == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Redirect URI cannot be null."
            );
        }

        return redirectUri;
    }

    // Getters

    public UUID getId() {
        return id;
    }

    public UUID getClientId() {
        return clientId;
    }

    public RedirectUri getRedirectUri() {
        return redirectUri;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}