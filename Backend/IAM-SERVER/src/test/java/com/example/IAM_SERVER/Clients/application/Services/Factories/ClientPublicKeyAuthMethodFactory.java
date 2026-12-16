package com.example.IAM_SERVER.Clients.application.Services.Factories;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyValidator;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientPublicKeySupportedAlgorithmRepositoryPort;

import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientPublicKeyAuthMethodFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientPublicKeyAuthMethodFactoryTest {

    private FakeAlgorithmRepository algorithmRepository;
    private FakePemConverter pemConverter;
    private FakePublicKeyValidator publicKeyValidator;

    private ClientPublicKeyAuthMethodFactory factory;

    private UUID clientAuthenticationId;
    private UUID algorithmId;

    private ClientPublicKeySupportedAlgorithm algorithm;

    private PublicKey publicKey;
    private ClientPublicKey clientPublicKey;

    @BeforeEach
    void setUp() throws Exception {

        algorithmRepository = new FakeAlgorithmRepository();
        pemConverter = new FakePemConverter();
        publicKeyValidator = new FakePublicKeyValidator();

        factory = new ClientPublicKeyAuthMethodFactory(
                algorithmRepository,
                pemConverter,
                publicKeyValidator
        );

        clientAuthenticationId = UUID.randomUUID();
        algorithmId = UUID.randomUUID();

        algorithm = ClientPublicKeySupportedAlgorithm.reconstitute(
                algorithmId,
                "RS256",
                "RSA with SHA-256"
        );

        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(3072);

        KeyPair keyPair = generator.generateKeyPair();

        publicKey = keyPair.getPublic();

        clientPublicKey = ClientPublicKey.create(publicKey);

        algorithmRepository.algorithm = Optional.of(algorithm);

        pemConverter.decodedKey = publicKey;

        publicKeyValidator.validatedKey = clientPublicKey;
    }

    // ---------------------------------------------------------
    // SUCCESSFUL CREATION
    // ---------------------------------------------------------

    @Test
    void shouldCreatePublicKeyAuthenticationWhenRequestIsValid() {

        // Arrange
        ClientAuthenticationRequest input = validRequest();

        // Act
        ClientAuthenticationMethod result =
                factory.create(input, clientAuthenticationId);

        // Assert
        assertInstanceOf(
                ClientPublicKeyAuthentication.class,
                result
        );

        ClientPublicKeyAuthentication authentication =
                (ClientPublicKeyAuthentication) result;

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertEquals(
                input.keyId(),
                authentication.getKeyId()
        );

        assertEquals(
                algorithmId,
                authentication.getSupportedAlgorithmId()
        );

        assertSame(
                clientPublicKey,
                authentication.getPublicKey()
        );

        assertEquals(1, algorithmRepository.findByIdCalls);
        assertEquals(1, pemConverter.decodeCalls);
        assertEquals(1, publicKeyValidator.validateCalls);

        assertEquals(algorithmId, algorithmRepository.requestedId);
        assertEquals(input.publicKeyPem(), pemConverter.receivedPem);

        assertSame(publicKey, publicKeyValidator.receivedPublicKey);
        assertSame(algorithm, publicKeyValidator.receivedAlgorithm);
    }

    // ---------------------------------------------------------
    // INPUT VALIDATION
    // ---------------------------------------------------------

    @Test
    void shouldThrowExceptionWhenRequestIsNull() {

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(null, clientAuthenticationId)
        );

        assertNoDependenciesCalled();
    }

    @Test
    void shouldThrowExceptionWhenClientAuthenticationIdIsNull() {

        // Arrange
        ClientAuthenticationRequest input = validRequest();

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, null)
        );

        assertNoDependenciesCalled();
    }

    @Test
    void shouldThrowExceptionWhenKeyIdIsNull() {

        // Arrange
        ClientAuthenticationRequest input =
                new ClientAuthenticationRequest(
                        null,
                        algorithmId,
                        "VALID_PEM",
                        null
                );

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertNoDependenciesCalled();
    }

    @Test
    void shouldThrowExceptionWhenAlgorithmIdIsNull() {

        // Arrange
        ClientAuthenticationRequest input =
                new ClientAuthenticationRequest(
                        "key-123",
                        null,
                        "VALID_PEM",
                        null
                );

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertNoDependenciesCalled();
    }

    @Test
    void shouldThrowExceptionWhenPublicKeyPemIsNull() {

        // Arrange
        ClientAuthenticationRequest input =
                new ClientAuthenticationRequest(
                        "key-123",
                        algorithmId,
                        null,
                        null
                );

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertNoDependenciesCalled();
    }

    // ---------------------------------------------------------
    // ALGORITHM REPOSITORY
    // ---------------------------------------------------------

    @Test
    void shouldThrowExceptionWhenSupportedAlgorithmDoesNotExist() {

        // Arrange
        algorithmRepository.algorithm = Optional.empty();

        ClientAuthenticationRequest input = validRequest();

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertEquals(1, algorithmRepository.findByIdCalls);

        assertEquals(0, pemConverter.decodeCalls);
        assertEquals(0, publicKeyValidator.validateCalls);
    }

    // ---------------------------------------------------------
    // PEM CONVERSION
    // ---------------------------------------------------------

    @Test
    void shouldPropagateExceptionWhenPemConversionFails() {

        // Arrange
        IllegalArgumentException expectedException =
                new IllegalArgumentException("Invalid PEM");

        pemConverter.failure = expectedException;

        ClientAuthenticationRequest input = validRequest();

        // Act
        IllegalArgumentException actualException = assertThrows(
                IllegalArgumentException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        // Assert
        assertSame(expectedException, actualException);

        assertEquals(1, algorithmRepository.findByIdCalls);
        assertEquals(1, pemConverter.decodeCalls);

        assertEquals(0, publicKeyValidator.validateCalls);
    }

    // ---------------------------------------------------------
    // PUBLIC KEY VALIDATION
    // ---------------------------------------------------------

    @Test
    void shouldPropagateExceptionWhenPublicKeyValidationFails() {

        // Arrange
        IllegalArgumentException expectedException =
                new IllegalArgumentException("Invalid public key");

        publicKeyValidator.failure = expectedException;

        ClientAuthenticationRequest input = validRequest();

        // Act
        IllegalArgumentException actualException = assertThrows(
                IllegalArgumentException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        // Assert
        assertSame(expectedException, actualException);

        assertEquals(1, algorithmRepository.findByIdCalls);
        assertEquals(1, pemConverter.decodeCalls);
        assertEquals(1, publicKeyValidator.validateCalls);
    }

    // ---------------------------------------------------------
    // DOMAIN VALIDATION
    // ---------------------------------------------------------

    @Test
    void shouldRejectBlankKeyIdDuringDomainObjectCreation() {

        // Arrange
        ClientAuthenticationRequest input =
                new ClientAuthenticationRequest(
                        "   ",
                        algorithmId,
                        "VALID_PEM",
                        null
                );

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertEquals(1, algorithmRepository.findByIdCalls);
        assertEquals(1, pemConverter.decodeCalls);
        assertEquals(1, publicKeyValidator.validateCalls);
    }

    // ---------------------------------------------------------
    // HELPERS
    // ---------------------------------------------------------

    private ClientAuthenticationRequest validRequest() {

        return new ClientAuthenticationRequest(
                "key-123",
                algorithmId,
                "VALID_PEM",
                null
        );
    }

    private void assertNoDependenciesCalled() {

        assertEquals(0, algorithmRepository.findByIdCalls);
        assertEquals(0, pemConverter.decodeCalls);
        assertEquals(0, publicKeyValidator.validateCalls);
    }

    // ---------------------------------------------------------
    // FAKE DEPENDENCIES
    // ---------------------------------------------------------

    private static class FakeAlgorithmRepository
            implements ClientPublicKeySupportedAlgorithmRepositoryPort {

        private Optional<ClientPublicKeySupportedAlgorithm> algorithm =
                Optional.empty();

        private int findByIdCalls;
        private UUID requestedId;

        @Override
        public Optional<ClientPublicKeySupportedAlgorithm> findById(UUID id) {

            findByIdCalls++;
            requestedId = id;

            return algorithm;
        }

        @Override
        public Optional<ClientPublicKeySupportedAlgorithm> findByCode(
                String code
        ) {
            return Optional.empty();
        }

        @Override
        public List<ClientPublicKeySupportedAlgorithm> findAll() {
            return List.of();
        }
    }

    private static class FakePemConverter
            implements ClientPublicKeyPemConverter {

        private PublicKey decodedKey;
        private RuntimeException failure;

        private int decodeCalls;
        private String receivedPem;

        @Override
        public PublicKey decode(String pem) {

            decodeCalls++;
            receivedPem = pem;

            if (failure != null) {
                throw failure;
            }

            return decodedKey;
        }

        @Override
        public String encode(PublicKey publicKey) {
            throw new UnsupportedOperationException(
                    "Encode is not used by this factory"
            );
        }
    }

    private static class FakePublicKeyValidator
            implements ClientPublicKeyValidator {

        private ClientPublicKey validatedKey;
        private RuntimeException failure;

        private int validateCalls;

        private PublicKey receivedPublicKey;
        private ClientPublicKeySupportedAlgorithm receivedAlgorithm;

        @Override
        public ClientPublicKey validate(
                PublicKey publicKey,
                ClientPublicKeySupportedAlgorithm algorithm
        ) {

            validateCalls++;

            receivedPublicKey = publicKey;
            receivedAlgorithm = algorithm;

            if (failure != null) {
                throw failure;
            }

            return validatedKey;
        }
    }
}