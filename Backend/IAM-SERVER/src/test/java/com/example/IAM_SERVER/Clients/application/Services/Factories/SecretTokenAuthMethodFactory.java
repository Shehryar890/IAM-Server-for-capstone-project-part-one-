package com.example.IAM_SERVER.Clients.application.Services.Factories;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientSecretAuthPort.ClientSecretHasher;

import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.SecretTokenAuthMethodFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SecretTokenAuthMethodFactoryTest {

    private FakeClientSecretHasher secretHasher;

    private SecretTokenAuthMethodFactory factory;

    private UUID clientAuthenticationId;

    private SecretHash secretHash;

    @BeforeEach
    void setUp() {

        secretHasher = new FakeClientSecretHasher();

        factory = new SecretTokenAuthMethodFactory(
                secretHasher
        );

        clientAuthenticationId = UUID.randomUUID();

        secretHash = new SecretHash(
                "$argon2id$test-encoded-secret"
        );

        secretHasher.generatedHash = secretHash;
    }

    // ---------------------------------------------------------
    // SUCCESSFUL CREATION
    // ---------------------------------------------------------

    @Test
    void shouldCreateSecretTokenAuthenticationWhenRequestIsValid() {

        // Arrange
        ClientAuthenticationRequest input = validRequest();

        // Act
        ClientAuthenticationMethod result =
                factory.create(input, clientAuthenticationId);

        // Assert
        assertInstanceOf(
                SecretTokenAuthMethod.class,
                result
        );

        SecretTokenAuthMethod authentication =
                (SecretTokenAuthMethod) result;

        assertEquals(
                clientAuthenticationId,
                authentication.getClientAuthenticationId()
        );

        assertSame(
                secretHash,
                authentication.getSecretHash()
        );

        assertNull(authentication.getId());
        assertNull(authentication.getCreatedAt());
        assertNull(authentication.getUpdatedAt());

        assertEquals(1, secretHasher.hashCalls);

        assertEquals(
                input.secret(),
                secretHasher.receivedRawSecret
        );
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

        assertHasherNotCalled();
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

        assertHasherNotCalled();
    }

    // ---------------------------------------------------------
    // SECRET VALIDATION
    // ---------------------------------------------------------

    @Test
    void shouldThrowExceptionWhenSecretIsNull() {

        // Arrange
        ClientAuthenticationRequest input =
                new ClientAuthenticationRequest(
                        null,
                        null,
                        null,
                        null
                );

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertHasherNotCalled();
    }

    @Test
    void shouldThrowExceptionWhenSecretIsEmpty() {

        // Arrange
        ClientAuthenticationRequest input =
                requestWithSecret("");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertHasherNotCalled();
    }

    @Test
    void shouldThrowExceptionWhenSecretContainsOnlyWhitespace() {

        // Arrange
        ClientAuthenticationRequest input =
                requestWithSecret("   ");

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        assertHasherNotCalled();
    }

    // ---------------------------------------------------------
    // HASHING FAILURE
    // ---------------------------------------------------------

    @Test
    void shouldPropagateExceptionWhenSecretHashingFails() {

        // Arrange
        IllegalStateException expectedException =
                new IllegalStateException("Hashing failed");

        secretHasher.failure = expectedException;

        ClientAuthenticationRequest input = validRequest();

        // Act
        IllegalStateException actualException = assertThrows(
                IllegalStateException.class,
                () -> factory.create(input, clientAuthenticationId)
        );

        // Assert
        assertSame(expectedException, actualException);

        assertEquals(1, secretHasher.hashCalls);

        assertEquals(
                input.secret(),
                secretHasher.receivedRawSecret
        );
    }

    // ---------------------------------------------------------
    // HELPERS
    // ---------------------------------------------------------

    private ClientAuthenticationRequest validRequest() {

        return requestWithSecret("my-client-secret");
    }

    private ClientAuthenticationRequest requestWithSecret(
            String secret
    ) {

        return new ClientAuthenticationRequest(
                null,
                null,
                null,
                secret
        );
    }

    private void assertHasherNotCalled() {

        assertEquals(
                0,
                secretHasher.hashCalls
        );
    }

    // ---------------------------------------------------------
    // FAKE DEPENDENCY
    // ---------------------------------------------------------

    private static class FakeClientSecretHasher
            implements ClientSecretHasher {

        private SecretHash generatedHash;

        private RuntimeException failure;

        private int hashCalls;

        private String receivedRawSecret;

        @Override
        public SecretHash hash(String rawSecret) {

            hashCalls++;

            receivedRawSecret = rawSecret;

            if (failure != null) {
                throw failure;
            }

            return generatedHash;
        }

        @Override
        public boolean matches(
                String rawSecret,
                SecretHash storedHash
        ) {

            throw new UnsupportedOperationException(
                    "Matches is not used by this factory"
            );
        }
    }
}