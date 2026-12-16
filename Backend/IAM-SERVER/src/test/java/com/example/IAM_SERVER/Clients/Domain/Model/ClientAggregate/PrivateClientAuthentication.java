package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidPrivateClientAuthenticationException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.PrivateClientAuthentication;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PrivateClientAuthenticationTest {

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @Test
    void create_ShouldCreateAuthentication_WhenAllRequiredFieldsAreValid() {

        // Arrange
        UUID clientId = UUID.randomUUID();
        UUID authenticationMethodId = UUID.randomUUID();

        // Act
        PrivateClientAuthentication authentication =
                PrivateClientAuthentication.create(
                        clientId,
                        authenticationMethodId
                );

        // Assert
        assertNotNull(authentication);

        assertNull(authentication.getId());
        assertEquals(clientId, authentication.getClientId());
        assertEquals(
                authenticationMethodId,
                authentication.getAuthenticationMethodId()
        );
        assertNull(authentication.getCreatedAt());
    }

    @Test
    void create_ShouldThrowException_WhenClientIdIsNull() {

        // Arrange
        UUID authenticationMethodId = UUID.randomUUID();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.create(
                        null,
                        authenticationMethodId
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenAuthenticationMethodIdIsNull() {

        // Arrange
        UUID clientId = UUID.randomUUID();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.create(
                        clientId,
                        null
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenBothIdsAreNull() {

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.create(
                        null,
                        null
                )
        );
    }


    // --------------------------------------------------
    // RECONSTITUTE
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldReconstructAuthentication_WhenAllFieldsAreValid() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientId = UUID.randomUUID();
        UUID authenticationMethodId = UUID.randomUUID();
        Instant createdAt = Instant.now();

        // Act
        PrivateClientAuthentication authentication =
                PrivateClientAuthentication.reconstitute(
                        id,
                        clientId,
                        authenticationMethodId,
                        createdAt
                );

        // Assert
        assertNotNull(authentication);

        assertEquals(id, authentication.getId());
        assertEquals(clientId, authentication.getClientId());
        assertEquals(
                authenticationMethodId,
                authentication.getAuthenticationMethodId()
        );
        assertEquals(createdAt, authentication.getCreatedAt());
    }

    @Test
    void reconstitute_ShouldThrowException_WhenIdIsNull() {

        // Arrange
        UUID clientId = UUID.randomUUID();
        UUID authenticationMethodId = UUID.randomUUID();
        Instant createdAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.reconstitute(
                        null,
                        clientId,
                        authenticationMethodId,
                        createdAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenCreatedAtIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientId = UUID.randomUUID();
        UUID authenticationMethodId = UUID.randomUUID();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.reconstitute(
                        id,
                        clientId,
                        authenticationMethodId,
                        null
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenClientIdIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID authenticationMethodId = UUID.randomUUID();
        Instant createdAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.reconstitute(
                        id,
                        null,
                        authenticationMethodId,
                        createdAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenAuthenticationMethodIdIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientId = UUID.randomUUID();
        Instant createdAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidPrivateClientAuthenticationException.class,
                () -> PrivateClientAuthentication.reconstitute(
                        id,
                        clientId,
                        null,
                        createdAt
                )
        );
    }
}