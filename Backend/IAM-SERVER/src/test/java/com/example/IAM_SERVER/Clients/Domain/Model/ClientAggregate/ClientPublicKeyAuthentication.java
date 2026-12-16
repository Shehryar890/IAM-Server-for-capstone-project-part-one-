package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientPublicKeyAuthenticationTest {

    private final UUID clientAuthenticationId = UUID.randomUUID();

    private final UUID supportedAlgorithmId = UUID.randomUUID();

    private final ClientPublicKey publicKey = createValidPublicKey();

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @Test
    void create_ShouldCreateAuthentication_WhenAllInputsAreValid() {

        // Arrange
        String keyId = "client-key-001";

        // Act
        ClientPublicKeyAuthentication authentication =
                ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                );

        // Assert
        assertNotNull(authentication);

        assertEquals(keyId, authentication.getKeyId());

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertEquals(
                supportedAlgorithmId,
                authentication.getSupportedAlgorithmId()
        );

        assertSame(publicKey, authentication.getPublicKey());
    }

    @Test
    void create_ShouldTrimKeyId_WhenKeyIdContainsSurroundingWhitespace() {

        // Arrange
        String keyId = "  client-key-001  ";

        // Act
        ClientPublicKeyAuthentication authentication =
                ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                );

        // Assert
        assertEquals("client-key-001", authentication.getKeyId());
    }

    @Test
    void create_ShouldAcceptKeyId_WhenLengthIsExactly100Characters() {

        // Arrange
        String keyId = "a".repeat(100);

        // Act
        ClientPublicKeyAuthentication authentication =
                ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                );

        // Assert
        assertEquals(keyId, authentication.getKeyId());
        assertEquals(100, authentication.getKeyId().length());
    }

    @Test
    void create_ShouldThrowException_WhenKeyIdIsNull() {

        // Arrange
        String keyId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenKeyIdIsEmpty() {

        // Arrange
        String keyId = "";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenKeyIdContainsOnlyWhitespace() {

        // Arrange
        String keyId = "   ";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenKeyIdExceeds100Characters() {

        // Arrange
        String keyId = "a".repeat(101);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        keyId,
                        supportedAlgorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenClientAuthenticationIdIsNull() {

        // Arrange
        UUID authenticationId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        authenticationId,
                        "client-key-001",
                        supportedAlgorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenSupportedAlgorithmIdIsNull() {

        // Arrange
        UUID algorithmId = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        "client-key-001",
                        algorithmId,
                        publicKey
                )
        );
    }

    @Test
    void create_ShouldThrowException_WhenPublicKeyIsNull() {

        // Arrange
        ClientPublicKey key = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKeyAuthentication.create(
                        clientAuthenticationId,
                        "client-key-001",
                        supportedAlgorithmId,
                        key
                )
        );
    }

    // --------------------------------------------------
    // RECONSTITUTE
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldReconstructAuthentication_WhenAllInputsAreValid() {

        // Arrange
        String keyId = "client-key-001";

        // Act
        ClientPublicKeyAuthentication authentication =
                ClientPublicKeyAuthentication.reconstitute(
                        keyId,
                        clientAuthenticationId,
                        supportedAlgorithmId,
                        publicKey
                );

        // Assert
        assertNotNull(authentication);

        assertEquals(keyId, authentication.getKeyId());

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertEquals(
                supportedAlgorithmId,
                authentication.getSupportedAlgorithmId()
        );

        assertSame(publicKey, authentication.getPublicKey());
    }

    // --------------------------------------------------
    // TEST HELPERS
    // --------------------------------------------------

    private static ClientPublicKey createValidPublicKey() {

        try {
            BigInteger modulus = BigInteger.ONE
                    .shiftLeft(3071)
                    .setBit(0);

            BigInteger publicExponent = BigInteger.valueOf(65537);

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");

            PublicKey rsaPublicKey = keyFactory.generatePublic(
                    new RSAPublicKeySpec(modulus, publicExponent)
            );

            return ClientPublicKey.create(rsaPublicKey);

        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Could not create test RSA public key.",
                    exception
            );
        }
    }
}