package com.example.IAM_SERVER.Clients.Domain.Model;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidSecretTokenAuthMethodException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SecretTokenAuthMethodTest {

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @Test
    void create_ShouldCreateAuthentication_WhenAllFieldsAreValid() {

        // Arrange
        UUID clientAuthenticationId = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();

        // Act
        SecretTokenAuthMethod authentication =
                SecretTokenAuthMethod.create(
                        clientAuthenticationId,
                        secretHash
                );

        // Assert
        assertNotNull(authentication);

        assertNull(authentication.getId());

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertEquals(secretHash, authentication.getSecretHash());

        assertNull(authentication.getCreatedAt());
        assertNull(authentication.getUpdatedAt());
    }


    @Test
    void create_ShouldThrowException_WhenClientAuthenticationIdIsNull() {

        // Arrange
        SecretHash secretHash = createValidSecretHash();

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.create(
                        null,
                        secretHash
                )
        );
    }


    @Test
    void create_ShouldThrowException_WhenSecretHashIsNull() {

        // Arrange
        UUID clientAuthenticationId = UUID.randomUUID();

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.create(
                        clientAuthenticationId,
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
        UUID clientAuthenticationId = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();
        Instant createdAt = Instant.now();
        Instant updatedAt = createdAt.plusSeconds(60);

        // Act
        SecretTokenAuthMethod authentication =
                SecretTokenAuthMethod.reconstitute(
                        id,
                        clientAuthenticationId,
                        secretHash,
                        createdAt,
                        updatedAt
                );

        // Assert
        assertNotNull(authentication);

        assertEquals(id, authentication.getId());

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertEquals(secretHash, authentication.getSecretHash());

        assertEquals(createdAt, authentication.getCreatedAt());
        assertEquals(updatedAt, authentication.getUpdatedAt());
    }


    @Test
    void reconstitute_ShouldThrowException_WhenIdIsNull() {

        // Arrange
        UUID clientAuthenticationId = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();
        Instant createdAt = Instant.now();
        Instant updatedAt = createdAt.plusSeconds(60);

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.reconstitute(
                        null,
                        clientAuthenticationId,
                        secretHash,
                        createdAt,
                        updatedAt
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenClientAuthenticationIdIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();
        Instant createdAt = Instant.now();
        Instant updatedAt = createdAt.plusSeconds(60);

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.reconstitute(
                        id,
                        null,
                        secretHash,
                        createdAt,
                        updatedAt
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenSecretHashIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientAuthenticationId = UUID.randomUUID();
        Instant createdAt = Instant.now();
        Instant updatedAt = createdAt.plusSeconds(60);

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.reconstitute(
                        id,
                        clientAuthenticationId,
                        null,
                        createdAt,
                        updatedAt
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenCreatedAtIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientAuthenticationId = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();
        Instant updatedAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.reconstitute(
                        id,
                        clientAuthenticationId,
                        secretHash,
                        null,
                        updatedAt
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenUpdatedAtIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        UUID clientAuthenticationId = UUID.randomUUID();
        SecretHash secretHash = createValidSecretHash();
        Instant createdAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidSecretTokenAuthMethodException.class,
                () -> SecretTokenAuthMethod.reconstitute(
                        id,
                        clientAuthenticationId,
                        secretHash,
                        createdAt,
                        null
                )
        );
    }


    // --------------------------------------------------
    // HELPER
    // --------------------------------------------------

    private static SecretHash createValidSecretHash() {

        return new SecretHash(
                "$argon2id$v=19$m=65536,t=3,p=1$exampleSalt$exampleHash"
        );
    }
}