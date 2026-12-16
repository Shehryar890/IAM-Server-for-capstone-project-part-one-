package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.PublicKeyAuthMethodadapters;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.security.KeyFactory;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class RsaClientPublicKeyPemConverterTest {

    private final RsaClientPublicKeyPemConverter converter =
            new RsaClientPublicKeyPemConverter();

    private static final String PEM_HEADER =
            "-----BEGIN PUBLIC KEY-----";

    private static final String PEM_FOOTER =
            "-----END PUBLIC KEY-----";


    // -------------------------------------------------------
    // DECODE
    // -------------------------------------------------------

    @Test
    void decode_shouldReturnRsaPublicKey_whenValidPemIsProvided()
            throws Exception {

        // Arrange
        PublicKey originalKey = generateRsaKeyPair().getPublic();

        String pem = converter.encode(originalKey);

        // Act
        PublicKey result = converter.decode(pem);

        // Assert
        assertNotNull(result);
        assertEquals("RSA", result.getAlgorithm());

        assertArrayEquals(
                originalKey.getEncoded(),
                result.getEncoded()
        );
    }


    @Test
    void decode_shouldSuccessfullyDecode_whenPemContainsSurroundingWhitespace()
            throws Exception {

        // Arrange
        PublicKey originalKey = generateRsaKeyPair().getPublic();

        String pem = converter.encode(originalKey);

        String modifiedPem = "  \n" + pem + "\n  ";

        // Act
        PublicKey result = converter.decode(modifiedPem);

        // Assert
        assertNotNull(result);

        assertArrayEquals(
                originalKey.getEncoded(),
                result.getEncoded()
        );
    }


    @Test
    void decode_shouldSuccessfullyDecode_whenBase64ContainsLineBreaks()
            throws Exception {

        // Arrange
        PublicKey originalKey = generateRsaKeyPair().getPublic();

        String pem = converter.encode(originalKey);

        // Act
        PublicKey result = converter.decode(pem);

        // Assert
        assertNotNull(result);

        assertArrayEquals(
                originalKey.getEncoded(),
                result.getEncoded()
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemIsNull() {

        // Arrange
        String pem = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemIsEmpty() {

        // Arrange
        String pem = "";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemIsBlank() {

        // Arrange
        String pem = "   \n\t ";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemExceedsMaximumLength() {

        // Arrange
        String pem = "A".repeat(16_385);

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemHeaderIsMissing() {

        // Arrange
        String pem =
                "INVALID HEADER\n" +
                        "YWJjZGVm\n" +
                        PEM_FOOTER;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenPemFooterIsMissing() {

        // Arrange
        String pem =
                PEM_HEADER + "\n" +
                        "YWJjZGVm";

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenBase64ContentIsEmpty() {

        // Arrange
        String pem =
                PEM_HEADER + "\n" +
                        PEM_FOOTER;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenBase64ContentIsInvalid() {

        // Arrange
        String pem =
                PEM_HEADER + "\n" +
                        "INVALID@BASE64!!!" + "\n" +
                        PEM_FOOTER;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    @Test
    void decode_shouldThrowClientDomainException_whenDecodedBytesAreNotValidRsaKey()
            throws Exception {

        // Arrange
        byte[] invalidKeyBytes =
                "This is not an RSA public key"
                        .getBytes(StandardCharsets.UTF_8);

        String invalidBase64 =
                Base64.getEncoder().encodeToString(invalidKeyBytes);

        String pem =
                PEM_HEADER + "\n" +
                        invalidBase64 + "\n" +
                        PEM_FOOTER;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.decode(pem)
        );
    }


    // -------------------------------------------------------
    // ENCODE
    // -------------------------------------------------------

    @Test
    void encode_shouldReturnValidPem_whenRsaPublicKeyIsProvided()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaKeyPair().getPublic();

        // Act
        String result = converter.encode(publicKey);

        // Assert
        assertNotNull(result);

        assertTrue(result.startsWith(PEM_HEADER + "\n"));
        assertTrue(result.endsWith("\n" + PEM_FOOTER));

        assertTrue(result.contains(PEM_HEADER));
        assertTrue(result.contains(PEM_FOOTER));
    }


    @Test
    void encode_shouldThrowClientDomainException_whenPublicKeyIsNull() {

        // Arrange
        PublicKey publicKey = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.encode(publicKey)
        );
    }


    @Test
    void encode_shouldThrowClientDomainException_whenPublicKeyIsNotRsa()
            throws Exception {

        // Arrange
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("EC");

        generator.initialize(256);

        PublicKey publicKey =
                generator.generateKeyPair().getPublic();

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> converter.encode(publicKey)
        );
    }


    @Test
    void encode_shouldWrapBase64LinesAt64Characters_whenRsaKeyIsProvided()
            throws Exception {

        // Arrange
        PublicKey publicKey = generateRsaKeyPair().getPublic();

        // Act
        String result = converter.encode(publicKey);

        // Assert
        String base64Content = result
                .replace(PEM_HEADER, "")
                .replace(PEM_FOOTER, "")
                .trim();

        String[] lines = base64Content.split("\n");

        for (int i = 0; i < lines.length - 1; i++) {
            assertEquals(64, lines[i].length());
        }

        assertTrue(lines[lines.length - 1].length() <= 64);
    }


    @Test
    void encodeAndDecode_shouldRecoverOriginalPublicKey_whenValidRsaKeyIsProvided()
            throws Exception {

        // Arrange
        PublicKey originalKey = generateRsaKeyPair().getPublic();

        // Act
        String encodedPem = converter.encode(originalKey);

        PublicKey decodedKey = converter.decode(encodedPem);

        // Assert
        assertNotNull(decodedKey);

        assertArrayEquals(
                originalKey.getEncoded(),
                decodedKey.getEncoded()
        );
    }


    // -------------------------------------------------------
    // TEST HELPERS
    // -------------------------------------------------------

    private KeyPair generateRsaKeyPair() throws Exception {

        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");

        generator.initialize(2048);

        return generator.generateKeyPair();
    }
}