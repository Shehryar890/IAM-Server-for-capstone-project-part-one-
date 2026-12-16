package com.example.IAM_SERVER.Clients.application.Services.Factories;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.AuthMethodType;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactory;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactorySelector;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientPublicKeyAuthMethodFactory;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.SecretTokenAuthMethodFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthMethodFactorySelectorTest {

    private AuthMethodFactorySelector selector;

    private ClientPublicKeyAuthMethodFactory publicKeyFactory;
    private SecretTokenAuthMethodFactory secretTokenFactory;

    @BeforeEach
    void setUp() {

        publicKeyFactory = new ClientPublicKeyAuthMethodFactory(
                null,
                null,
                null
        );

        secretTokenFactory = new SecretTokenAuthMethodFactory(
                null
        );

        selector = new AuthMethodFactorySelector(
                publicKeyFactory,
                secretTokenFactory
        );
    }

    @Test
    void shouldReturnPublicKeyFactoryWhenAuthenticationTypeIsPrivateKeyJwt() {

        // Arrange
        AuthMethodType type = AuthMethodType.PRIVATE_KEY_JWT;

        // Act
        AuthMethodFactory result = selector.getFactory(type);

        // Assert
        assertSame(publicKeyFactory, result);
    }

    @Test
    void shouldReturnSecretTokenFactoryWhenAuthenticationTypeIsClientSecretBasic() {

        // Arrange
        AuthMethodType type = AuthMethodType.CLIENT_SECRET_BASIC;

        // Act
        AuthMethodFactory result = selector.getFactory(type);

        // Assert
        assertSame(secretTokenFactory, result);
    }

    @Test
    void shouldThrowExceptionWhenAuthenticationTypeIsNull() {

        // Arrange
        AuthMethodType type = null;

        // Act & Assert
        assertThrows(
                ClientDomainException.class,
                () -> selector.getFactory(type)
        );
    }
}