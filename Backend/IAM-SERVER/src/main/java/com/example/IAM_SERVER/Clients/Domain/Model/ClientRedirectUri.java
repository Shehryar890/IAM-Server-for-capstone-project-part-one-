package com.example.IAM_SERVER.Clients.Domain.Model;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.RedirectUri;

import java.time.Instant;
import java.util.UUID;

public class ClientRedirectUri {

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
                    "Client redirect URI ID cannot be null."
            );
        }

        if (createdAt == null || updatedAt == null) {
            throw new ClientDomainException(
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
                    "Client ID cannot be null."
            );
        }

        return clientId;
    }

    // Validates the redirect URI value object.
    private RedirectUri validateRedirectUri(RedirectUri redirectUri) {
        if (redirectUri == null) {
            throw new ClientDomainException(
                    "Redirect URI cannot be null."
            );
        }

        return redirectUri;
    }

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
