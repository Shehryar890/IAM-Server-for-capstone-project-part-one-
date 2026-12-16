package com.example.IAM_SERVER.Clients.Domain.Model;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientPublicKeySupportedAlgorithmTest {

    // --------------------------------------------------
    // RECONSTITUTE
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldCreateAlgorithm_WhenAllFieldsAreValid() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";
        String description = "RSA Signature with SHA-256";

        // Act
        ClientPublicKeySupportedAlgorithm algorithm =
                ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        description
                );

        // Assert
        assertNotNull(algorithm);
        assertEquals(id, algorithm.getId());
        assertEquals(code, algorithm.getCode());
        assertEquals(description, algorithm.getDescription());
    }


    @Test
    void reconstitute_ShouldThrowException_WhenIdIsNull() {

        // Arrange
        String code = "RS256";
        String description = "RSA Signature with SHA-256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        null,
                        code,
                        description
                )
        );
    }


    // --------------------------------------------------
    // CODE VALIDATION
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldThrowException_WhenCodeIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        String description = "RSA Signature with SHA-256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        null,
                        description
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenCodeIsEmpty() {

        // Arrange
        UUID id = UUID.randomUUID();
        String description = "RSA Signature with SHA-256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        "",
                        description
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenCodeIsBlank() {

        // Arrange
        UUID id = UUID.randomUUID();
        String description = "RSA Signature with SHA-256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        "   ",
                        description
                )
        );
    }


    @Test
    void reconstitute_ShouldAcceptCode_WhenLengthIsExactly20Characters() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "A".repeat(20);
        String description = "Valid algorithm description";

        // Act
        ClientPublicKeySupportedAlgorithm algorithm =
                ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        description
                );

        // Assert
        assertEquals(code, algorithm.getCode());
        assertEquals(20, algorithm.getCode().length());
    }


    @Test
    void reconstitute_ShouldThrowException_WhenCodeExceeds20Characters() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "A".repeat(21);
        String description = "Valid algorithm description";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        description
                )
        );
    }


    // --------------------------------------------------
    // DESCRIPTION VALIDATION
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldThrowException_WhenDescriptionIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        null
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenDescriptionIsEmpty() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        ""
                )
        );
    }


    @Test
    void reconstitute_ShouldThrowException_WhenDescriptionIsBlank() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        "   "
                )
        );
    }


    @Test
    void reconstitute_ShouldAcceptDescription_WhenLengthIsExactly255Characters() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";
        String description = "A".repeat(255);

        // Act
        ClientPublicKeySupportedAlgorithm algorithm =
                ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        description
                );

        // Assert
        assertEquals(description, algorithm.getDescription());
        assertEquals(255, algorithm.getDescription().length());
    }


    @Test
    void reconstitute_ShouldThrowException_WhenDescriptionExceeds255Characters() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "RS256";
        String description = "A".repeat(256);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeySupportedAlgorithm.reconstitute(
                        id,
                        code,
                        description
                )
        );
    }
}