package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientRedirectUriTest {

    private final UUID clientId = UUID.randomUUID();

    private final RedirectUri redirectUri = createValidRedirectUri();

    private final UUID redirectUriId = UUID.randomUUID();

    private final Instant createdAt =
            Instant.parse("2026-01-01T10:00:00Z");

    private final Instant updatedAt =
            Instant.parse("2026-01-02T10:00:00Z");

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @Test
    void create_ShouldCreateClientRedirectUri_WhenInputsAreValid() {

        // Arrange

        // Act
        ClientRedirectUri result =
                ClientRedirectUri.create(clientId, redirectUri);

        // Assert
        assertNotNull(result);

        assertNull(result.getId());

        assertEquals(clientId, result.getClientId());

        assertSame(redirectUri, result.getRedirectUri());

        assertNull(result.getCreatedAt());

        assertNull(result.getUpdatedAt());
    }

    @Test
    void create_ShouldThrowException_WhenClientIdIsNull() {

        // Arrange
        UUID invalidClientId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.create(
                        invalidClientId,
                        redirectUri
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenRedirectUriIsNull() {

        // Arrange
        RedirectUri invalidRedirectUri = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.create(
                        clientId,
                        invalidRedirectUri
                )
        );
    }

    // --------------------------------------------------
    // RECONSTITUTE
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldReconstructClientRedirectUri_WhenInputsAreValid() {

        // Arrange

        // Act
        ClientRedirectUri result =
                ClientRedirectUri.reconstitute(
                        redirectUriId,
                        clientId,
                        redirectUri,
                        createdAt,
                        updatedAt
                );

        // Assert
        assertNotNull(result);

        assertEquals(redirectUriId, result.getId());

        assertEquals(clientId, result.getClientId());

        assertSame(redirectUri, result.getRedirectUri());

        assertEquals(createdAt, result.getCreatedAt());

        assertEquals(updatedAt, result.getUpdatedAt());
    }

    @Test
    void reconstitute_ShouldThrowException_WhenIdIsNull() {

        // Arrange
        UUID invalidId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.reconstitute(
                        invalidId,
                        clientId,
                        redirectUri,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenClientIdIsNull() {

        // Arrange
        UUID invalidClientId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.reconstitute(
                        redirectUriId,
                        invalidClientId,
                        redirectUri,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenRedirectUriIsNull() {

        // Arrange
        RedirectUri invalidRedirectUri = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.reconstitute(
                        redirectUriId,
                        clientId,
                        invalidRedirectUri,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenCreatedAtIsNull() {

        // Arrange
        Instant invalidCreatedAt = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.reconstitute(
                        redirectUriId,
                        clientId,
                        redirectUri,
                        invalidCreatedAt,
                        updatedAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenUpdatedAtIsNull() {

        // Arrange
        Instant invalidUpdatedAt = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientRedirectUri.reconstitute(
                        redirectUriId,
                        clientId,
                        redirectUri,
                        createdAt,
                        invalidUpdatedAt
                )
        );
    }

    // --------------------------------------------------
    // TEST HELPERS
    // --------------------------------------------------

    private static RedirectUri createValidRedirectUri() {

            return new RedirectUri("https://example.com/callback");
        }
    }
