package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.SecretTokenMethod;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Argon2ClientSecretHasherTest {

    private final Argon2ClientSecretHasher hasher =
            new Argon2ClientSecretHasher();


    // -------------------------------------------------------
    // HASH
    // -------------------------------------------------------

    @Test
    void hash_shouldReturnSecretHash_whenValidSecretIsProvided() {

        // Arrange
        String rawSecret = "MySecureClientSecret123!";

        // Act
        SecretHash result = hasher.hash(rawSecret);

        // Assert
        assertNotNull(result);
        assertNotNull(result.value());

        assertNotEquals(rawSecret, result.value());
        assertFalse(result.value().isBlank());
    }


    @Test
    void hash_shouldThrowClientDomainException_whenSecretIsNull() {

        // Arrange
        String rawSecret = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> hasher.hash(rawSecret)
        );
    }


    @Test
    void hash_shouldThrowClientDomainException_whenSecretIsEmpty() {

        // Arrange
        String rawSecret = "";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> hasher.hash(rawSecret)
        );
    }


    @Test
    void hash_shouldThrowClientDomainException_whenSecretIsBlank() {

        // Arrange
        String rawSecret = "   \t\n";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> hasher.hash(rawSecret)
        );
    }


    @Test
    void hash_shouldGenerateDifferentHashes_whenSameSecretIsHashedRepeatedly() {

        // Arrange
        String rawSecret = "MySecureClientSecret123!";

        // Act
        SecretHash firstHash = hasher.hash(rawSecret);
        SecretHash secondHash = hasher.hash(rawSecret);

        // Assert
        assertNotEquals(
                firstHash.value(),
                secondHash.value()
        );
    }


    // -------------------------------------------------------
    // MATCHES
    // -------------------------------------------------------

    @Test
    void matches_shouldReturnTrue_whenRawSecretMatchesStoredHash() {

        // Arrange
        String rawSecret = "MySecureClientSecret123!";
        SecretHash storedHash = hasher.hash(rawSecret);

        // Act
        boolean result = hasher.matches(rawSecret, storedHash);

        // Assert
        assertTrue(result);
    }


    @Test
    void matches_shouldReturnFalse_whenRawSecretDoesNotMatchStoredHash() {

        // Arrange
        String originalSecret = "MySecureClientSecret123!";
        String incorrectSecret = "DifferentSecret456!";

        SecretHash storedHash = hasher.hash(originalSecret);

        // Act
        boolean result = hasher.matches(incorrectSecret, storedHash);

        // Assert
        assertFalse(result);
    }


    @Test
    void matches_shouldReturnFalse_whenRawSecretIsNull() {

        // Arrange
        SecretHash storedHash =
                hasher.hash("MySecureClientSecret123!");

        // Act
        boolean result = hasher.matches(null, storedHash);

        // Assert
        assertFalse(result);
    }


    @Test
    void matches_shouldReturnFalse_whenStoredHashIsNull() {

        // Arrange
        String rawSecret = "MySecureClientSecret123!";

        // Act
        boolean result = hasher.matches(rawSecret, null);

        // Assert
        assertFalse(result);
    }


    @Test
    void matches_shouldReturnFalse_whenBothInputsAreNull() {

        // Arrange
        String rawSecret = null;
        SecretHash storedHash = null;

        // Act
        boolean result = hasher.matches(rawSecret, storedHash);

        // Assert
        assertFalse(result);
    }
}