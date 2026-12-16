package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;

import static org.junit.jupiter.api.Assertions.*;

class ClientPublicKeyTest {

    @Test
    void create_ShouldCreateClientPublicKey_WhenRSAKeyIsExactly3072Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRSAKey(3072);

        // Act
        ClientPublicKey clientPublicKey = ClientPublicKey.create(publicKey);

        // Assert
        assertNotNull(clientPublicKey);
        assertSame(publicKey, clientPublicKey.getPublicKey());
    }

    @Test
    void create_ShouldCreateClientPublicKey_WhenRSAKeyIsGreaterThan3072Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRSAKey(4096);

        // Act
        ClientPublicKey clientPublicKey = ClientPublicKey.create(publicKey);

        // Assert
        assertNotNull(clientPublicKey);
        assertSame(publicKey, clientPublicKey.getPublicKey());
    }

    @Test
    void create_ShouldThrowException_WhenPublicKeyIsNull() {

        // Arrange
        PublicKey publicKey = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKey.create(publicKey)
        );
    }

    @Test
    void create_ShouldThrowException_WhenPublicKeyIsNotRSA()
            throws Exception {

        // Arrange
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("EC");

        generator.initialize(new ECGenParameterSpec("secp256r1"));

        PublicKey publicKey = generator.generateKeyPair().getPublic();

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKey.create(publicKey)
        );
    }

    @Test
    void create_ShouldThrowException_WhenRSAKeyIsSmallerThan3072Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRSAKey(2048);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKey.create(publicKey)
        );
    }

    @Test
    void create_ShouldThrowException_WhenRSAKeyIs3071Bits()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRSAKey(3071);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> ClientPublicKey.create(publicKey)
        );
    }

    @Test
    void getPublicKey_ShouldReturnOriginalPublicKey_WhenCalled()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRSAKey(3072);

        ClientPublicKey clientPublicKey =
                ClientPublicKey.create(publicKey);

        // Act
        PublicKey actualPublicKey = clientPublicKey.getPublicKey();

        // Assert
        assertSame(publicKey, actualPublicKey);
    }

    private PublicKey generateRSAKey(int keySize) throws Exception {

        BigInteger modulus = BigInteger.ONE
                .shiftLeft(keySize - 1)
                .setBit(0);

        BigInteger publicExponent = BigInteger.valueOf(65537);

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");

        return keyFactory.generatePublic(
                new RSAPublicKeySpec(modulus, publicExponent)
        );
    }
}