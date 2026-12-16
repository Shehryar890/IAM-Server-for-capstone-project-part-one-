package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.PublicKeyAuthMethodadapters;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;

import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;

import static org.junit.jupiter.api.Assertions.*;

class RsaClientPublicKeyValidatorTest {

    private final RsaClientPublicKeyValidator validator =
            new RsaClientPublicKeyValidator();

    // -------------------------------------------------------
    // VALIDATION SUCCESS
    // -------------------------------------------------------

    @Test
    void validate_shouldReturnClientPublicKey_whenValidRsaKeyAndRS256AreProvided()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);
        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS256");

        // Act
        ClientPublicKey result =
                validator.validate(publicKey, algorithm);

        // Assert
        assertNotNull(result);
        assertSame(publicKey, result.getPublicKey());
    }


    @Test
    void validate_shouldReturnClientPublicKey_whenValidRsaKeyAndRS384AreProvided()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);
        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS384");

        // Act
        ClientPublicKey result =
                validator.validate(publicKey, algorithm);

        // Assert
        assertNotNull(result);
        assertSame(publicKey, result.getPublicKey());
    }


    @Test
    void validate_shouldReturnClientPublicKey_whenValidRsaKeyAndRS512AreProvided()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);
        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS512");

        // Act
        ClientPublicKey result =
                validator.validate(publicKey, algorithm);

        // Assert
        assertNotNull(result);
        assertSame(publicKey, result.getPublicKey());
    }


    // -------------------------------------------------------
    // NULL INPUTS
    // -------------------------------------------------------

    @Test
    void validate_shouldThrowClientDomainException_whenPublicKeyIsNull()
            throws Exception {

        // Arrange
        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS256");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(null, algorithm)
        );
    }


    @Test
    void validate_shouldThrowClientDomainException_whenAlgorithmIsNull()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(publicKey, null)
        );
    }


    // -------------------------------------------------------
    // UNSUPPORTED ALGORITHM
    // -------------------------------------------------------

    @Test
    void validate_shouldThrowClientDomainException_whenAlgorithmIsUnsupported()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);

        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("HS256");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(publicKey, algorithm)
        );
    }


    @Test
    void validate_shouldThrowClientDomainException_whenAlgorithmCodeIsLowercase()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);

        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("rs256");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(publicKey, algorithm)
        );
    }


    // -------------------------------------------------------
    // INVALID PUBLIC KEY TYPE
    // -------------------------------------------------------

    @Test
    void validate_shouldThrowClientDomainException_whenPublicKeyIsNotRsa()
            throws Exception {

        // Arrange
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("EC");

        generator.initialize(256);

        PublicKey publicKey =
                generator.generateKeyPair().getPublic();

        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS256");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(publicKey, algorithm)
        );
    }


    // -------------------------------------------------------
    // RSA KEY SIZE VALIDATION
    // -------------------------------------------------------

    @Test
    void validate_shouldThrowClientDomainException_whenRsaKeyIsSmallerThan3072Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(2048);

        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS256");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> validator.validate(publicKey, algorithm)
        );
    }


    @Test
    void validate_shouldAcceptRsaKey_whenKeySizeIsExactly3072Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaPublicKey(3072);

        ClientPublicKeySupportedAlgorithm algorithm =
                createAlgorithm("RS256");

        // Act
        ClientPublicKey result =
                validator.validate(publicKey, algorithm);

        // Assert
        assertNotNull(result);
        assertSame(publicKey, result.getPublicKey());
    }


    // -------------------------------------------------------
    // TEST HELPERS
    // -------------------------------------------------------

    private PublicKey generateRsaPublicKey(int keySize)
            throws Exception {

        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");

        generator.initialize(keySize);

        KeyPair keyPair = generator.generateKeyPair();

        return keyPair.getPublic();
    }


    private ClientPublicKeySupportedAlgorithm createAlgorithm(
            String code
    ) {

        return ClientPublicKeySupportedAlgorithm.reconstitute(
                java.util.UUID.randomUUID(),
                code,
                "Test signing algorithm"
        );
    }
}