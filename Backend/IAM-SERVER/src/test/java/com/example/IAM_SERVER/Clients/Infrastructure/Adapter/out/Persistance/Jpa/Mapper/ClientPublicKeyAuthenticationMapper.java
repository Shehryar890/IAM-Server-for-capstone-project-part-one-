package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeyAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientPublicKeyAuthenticationMapperTest {

    @Mock
    private ClientPublicKeyPemConverter pemConverter;

    @Mock
    private ClientPublicKeyAuthentication domain;

    @Mock
    private ClientPublicKey clientPublicKey;

    @Mock
    private PrivateClientAuthenticationEntity clientAuthenticationEntity;

    @Mock
    private ClientPublicKeySupportedAlgorithmEntity supportedAlgorithmEntity;

    @InjectMocks
    private ClientPublicKeyAuthenticationMapper mapper;

    private PublicKey publicKey;

    private String keyId;

    private String publicKeyPem;

    private UUID clientAuthenticationId;

    private UUID supportedAlgorithmId;

    @BeforeEach
    void setUp() throws Exception {

        KeyPairGenerator keyPairGenerator =
                KeyPairGenerator.getInstance("RSA");

        keyPairGenerator.initialize(3072);

        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        publicKey = keyPair.getPublic();

        keyId = "test-key-001";

        publicKeyPem = "-----BEGIN PUBLIC KEY-----TEST-----END PUBLIC KEY-----";

        clientAuthenticationId = UUID.randomUUID();

        supportedAlgorithmId = UUID.randomUUID();
    }

    // ---------------------------------------------------------
    // toEntity()
    // ---------------------------------------------------------

    @Test
    void toEntity_shouldMapAllFields_whenValidDomainObjectIsProvided() {

        // Arrange
        when(domain.getKeyId()).thenReturn(keyId);

        when(domain.getPublicKey()).thenReturn(clientPublicKey);

        when(clientPublicKey.getPublicKey()).thenReturn(publicKey);

        when(pemConverter.encode(publicKey)).thenReturn(publicKeyPem);

        // Act
        ClientPublicKeyAuthenticationEntity result =
                mapper.toEntity(
                        domain,
                        clientAuthenticationEntity,
                        supportedAlgorithmEntity
                );

        // Assert
        assertNotNull(result);

        assertEquals(keyId, result.getKeyId());

        assertEquals(publicKeyPem, result.getPublicKey());

        assertSame(
                clientAuthenticationEntity,
                result.getClientAuthentication()
        );

        assertSame(
                supportedAlgorithmEntity,
                result.getSupportedAlgorithm()
        );

        verify(pemConverter).encode(publicKey);
    }

    @Test
    void toEntity_shouldPropagateException_whenPemEncodingFails() {

        // Arrange
        RuntimeException expectedException =
                new RuntimeException("PEM encoding failed");

        when(domain.getKeyId()).thenReturn(keyId);

        when(domain.getPublicKey()).thenReturn(clientPublicKey);

        when(clientPublicKey.getPublicKey()).thenReturn(publicKey);

        when(pemConverter.encode(publicKey))
                .thenThrow(expectedException);

        // Act
        RuntimeException actualException = assertThrows(
                RuntimeException.class,
                () -> mapper.toEntity(
                        domain,
                        clientAuthenticationEntity,
                        supportedAlgorithmEntity
                )
        );

        // Assert
        assertSame(expectedException, actualException);

        verify(pemConverter).encode(publicKey);
    }

    // ---------------------------------------------------------
    // toDomain()
    // ---------------------------------------------------------

    @Test
    void toDomain_shouldReconstructDomainObject_whenValidEntityIsProvided()
            throws Exception {

        // Arrange
        UUID entityClientAuthenticationId = UUID.randomUUID();

        UUID entitySupportedAlgorithmId = UUID.randomUUID();

        ClientPublicKeyAuthenticationEntity entity =
                new ClientPublicKeyAuthenticationEntity();

        PrivateClientAuthenticationEntity clientAuthentication =
                mock(PrivateClientAuthenticationEntity.class);

        ClientPublicKeySupportedAlgorithmEntity supportedAlgorithm =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        entity.setKeyId(keyId);

        entity.setPublicKey(publicKeyPem);

        entity.setClientAuthentication(clientAuthentication);

        entity.setSupportedAlgorithm(supportedAlgorithm);

        when(clientAuthentication.getId())
                .thenReturn(entityClientAuthenticationId);

        when(supportedAlgorithm.getId())
                .thenReturn(entitySupportedAlgorithmId);

        when(pemConverter.decode(publicKeyPem))
                .thenReturn(publicKey);

        // Act
        ClientPublicKeyAuthentication result =
                mapper.toDomain(entity);

        // Assert
        assertNotNull(result);

        assertEquals(keyId, result.getKeyId());

        assertEquals(
                entityClientAuthenticationId,
                result.getClientAuthenticationId()
        );

        assertEquals(
                entitySupportedAlgorithmId,
                result.getSupportedAlgorithmId()
        );

        assertNotNull(result.getPublicKey());

        assertEquals(
                publicKey,
                result.getPublicKey().getPublicKey()
        );

        verify(pemConverter).decode(publicKeyPem);
    }

    @Test
    void toDomain_shouldPropagateException_whenPemDecodingFails() {

        // Arrange
        ClientPublicKeyAuthenticationEntity entity =
                new ClientPublicKeyAuthenticationEntity();

        entity.setKeyId(keyId);

        entity.setPublicKey(publicKeyPem);

        RuntimeException expectedException =
                new RuntimeException("PEM decoding failed");

        when(pemConverter.decode(publicKeyPem))
                .thenThrow(expectedException);

        // Act
        RuntimeException actualException = assertThrows(
                RuntimeException.class,
                () -> mapper.toDomain(entity)
        );

        // Assert
        assertSame(expectedException, actualException);

        verify(pemConverter).decode(publicKeyPem);
    }
}