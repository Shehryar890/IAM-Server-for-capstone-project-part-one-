package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeyAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientPublicKeyAuthenticationJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientPublicKeyAuthenticationMapper;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientPublicKeyAuthenticationRepositoryAdapterTest {

    @Mock
    private ClientPublicKeyAuthenticationJpaRepository jpaRepository;

    @Mock
    private ClientPublicKeyAuthenticationMapper mapper;

    @Mock
    private EntityManager entityManager;

    private ClientPublicKeyAuthenticationRepositoryAdapter adapter;

    private UUID clientAuthenticationId;
    private UUID supportedAlgorithmId;

    private ClientPublicKeyAuthentication authentication;

    private PrivateClientAuthenticationEntity clientAuthenticationEntity;
    private ClientPublicKeySupportedAlgorithmEntity supportedAlgorithmEntity;

    private ClientPublicKeyAuthenticationEntity authenticationEntity;

    private ClientPublicKeyAuthentication savedAuthentication;


    @BeforeEach
    void setUp() {

        clientAuthenticationId = UUID.randomUUID();
        supportedAlgorithmId = UUID.randomUUID();

        authentication = mock(ClientPublicKeyAuthentication.class);

        clientAuthenticationEntity = mock(PrivateClientAuthenticationEntity.class);
        supportedAlgorithmEntity = mock(ClientPublicKeySupportedAlgorithmEntity.class);

        authenticationEntity = mock(ClientPublicKeyAuthenticationEntity.class);

        savedAuthentication = mock(ClientPublicKeyAuthentication.class);

        adapter = new ClientPublicKeyAuthenticationRepositoryAdapter(
                jpaRepository,
                mapper
        );

        ReflectionTestUtils.setField(adapter, "entityManager", entityManager);
    }


    private void stubAuthenticationIds() {

        when(authentication.getClientAuthenticationId())
                .thenReturn(clientAuthenticationId);

        when(authentication.getSupportedAlgorithmId())
                .thenReturn(supportedAlgorithmId);
    }


    // ---------------------------------------------------------
    // SAVE
    // ---------------------------------------------------------

    @Test
    void save_shouldReturnSavedDomainObject_whenPersistenceSucceeds() {

        // Arrange

        stubAuthenticationIds();

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenReturn(clientAuthenticationEntity);

        when(entityManager.getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        )).thenReturn(supportedAlgorithmEntity);

        when(mapper.toEntity(
                authentication,
                clientAuthenticationEntity,
                supportedAlgorithmEntity
        )).thenReturn(authenticationEntity);

        when(jpaRepository.saveAndFlush(authenticationEntity))
                .thenReturn(authenticationEntity);

        when(mapper.toDomain(authenticationEntity))
                .thenReturn(savedAuthentication);


        // Act

        ClientPublicKeyAuthentication result = adapter.save(authentication);


        // Assert

        assertSame(savedAuthentication, result);

        verify(entityManager).getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        );

        verify(entityManager).getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        );

        verify(mapper).toEntity(
                authentication,
                clientAuthenticationEntity,
                supportedAlgorithmEntity
        );

        verify(jpaRepository).saveAndFlush(authenticationEntity);

        verify(mapper).toDomain(authenticationEntity);
    }


    @Test
    void save_shouldPropagateException_whenClientAuthenticationReferenceFails() {

        // Arrange

        when(authentication.getClientAuthenticationId())
                .thenReturn(clientAuthenticationId);

        RuntimeException exception = new RuntimeException("Entity reference failure");

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(authentication)
        );

        assertSame(exception, thrown);

        verify(entityManager, never()).getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        );

        verifyNoInteractions(mapper, jpaRepository);
    }


    @Test
    void save_shouldPropagateException_whenAlgorithmReferenceFails() {

        // Arrange

        stubAuthenticationIds();

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenReturn(clientAuthenticationEntity);

        RuntimeException exception = new RuntimeException("Algorithm reference failure");

        when(entityManager.getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        )).thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(authentication)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper, jpaRepository);
    }


    @Test
    void save_shouldPropagateException_whenDomainToEntityMappingFails() {

        // Arrange

        stubAuthenticationIds();

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenReturn(clientAuthenticationEntity);

        when(entityManager.getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        )).thenReturn(supportedAlgorithmEntity);

        RuntimeException exception = new RuntimeException("Mapping failure");

        when(mapper.toEntity(
                authentication,
                clientAuthenticationEntity,
                supportedAlgorithmEntity
        )).thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(authentication)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(jpaRepository);
    }


    @Test
    void save_shouldPropagateException_whenDatabaseSaveFails() {

        // Arrange

        stubAuthenticationIds();

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenReturn(clientAuthenticationEntity);

        when(entityManager.getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        )).thenReturn(supportedAlgorithmEntity);

        when(mapper.toEntity(
                authentication,
                clientAuthenticationEntity,
                supportedAlgorithmEntity
        )).thenReturn(authenticationEntity);

        RuntimeException exception = new RuntimeException("Database failure");

        when(jpaRepository.saveAndFlush(authenticationEntity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(authentication)
        );

        assertSame(exception, thrown);

        verify(mapper, never()).toDomain(any());
    }


    @Test
    void save_shouldPropagateException_whenEntityToDomainMappingFails() {

        // Arrange

        stubAuthenticationIds();

        when(entityManager.getReference(
                PrivateClientAuthenticationEntity.class,
                clientAuthenticationId
        )).thenReturn(clientAuthenticationEntity);

        when(entityManager.getReference(
                ClientPublicKeySupportedAlgorithmEntity.class,
                supportedAlgorithmId
        )).thenReturn(supportedAlgorithmEntity);

        when(mapper.toEntity(
                authentication,
                clientAuthenticationEntity,
                supportedAlgorithmEntity
        )).thenReturn(authenticationEntity);

        when(jpaRepository.saveAndFlush(authenticationEntity))
                .thenReturn(authenticationEntity);

        RuntimeException exception = new RuntimeException("Domain mapping failure");

        when(mapper.toDomain(authenticationEntity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(authentication)
        );

        assertSame(exception, thrown);

        verify(jpaRepository).saveAndFlush(authenticationEntity);
    }


    // ---------------------------------------------------------
    // FIND BY CLIENT AUTHENTICATION ID
    // ---------------------------------------------------------

    @Test
    void findByClientAuthenticationId_shouldReturnMappedObject_whenFound() {

        // Arrange

        when(jpaRepository.findByClientAuthenticationId(clientAuthenticationId))
                .thenReturn(Optional.of(authenticationEntity));

        when(mapper.toDomain(authenticationEntity))
                .thenReturn(savedAuthentication);


        // Act

        Optional<ClientPublicKeyAuthentication> result =
                adapter.findByClientAuthenticationId(clientAuthenticationId);


        // Assert

        assertTrue(result.isPresent());
        assertSame(savedAuthentication, result.get());

        verify(jpaRepository).findByClientAuthenticationId(clientAuthenticationId);
        verify(mapper).toDomain(authenticationEntity);
    }


    @Test
    void findByClientAuthenticationId_shouldReturnEmpty_whenNotFound() {

        // Arrange

        when(jpaRepository.findByClientAuthenticationId(clientAuthenticationId))
                .thenReturn(Optional.empty());


        // Act

        Optional<ClientPublicKeyAuthentication> result =
                adapter.findByClientAuthenticationId(clientAuthenticationId);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findByClientAuthenticationId(clientAuthenticationId);
        verifyNoInteractions(mapper);
    }


    @Test
    void findByClientAuthenticationId_shouldPropagateException_whenMappingFails() {

        // Arrange

        when(jpaRepository.findByClientAuthenticationId(clientAuthenticationId))
                .thenReturn(Optional.of(authenticationEntity));

        RuntimeException exception = new RuntimeException("Mapping failure");

        when(mapper.toDomain(authenticationEntity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByClientAuthenticationId(clientAuthenticationId)
        );

        assertSame(exception, thrown);
    }


    // ---------------------------------------------------------
    // FIND BY KEY ID
    // ---------------------------------------------------------

    @Test
    void findByKeyId_shouldReturnMappedObject_whenFound() {

        // Arrange

        String keyId = "key-123";

        when(jpaRepository.findByKeyId(keyId))
                .thenReturn(Optional.of(authenticationEntity));

        when(mapper.toDomain(authenticationEntity))
                .thenReturn(savedAuthentication);


        // Act

        Optional<ClientPublicKeyAuthentication> result =
                adapter.findByKeyId(keyId);


        // Assert

        assertTrue(result.isPresent());
        assertSame(savedAuthentication, result.get());

        verify(jpaRepository).findByKeyId(keyId);
        verify(mapper).toDomain(authenticationEntity);
    }


    @Test
    void findByKeyId_shouldReturnEmpty_whenNotFound() {

        // Arrange

        String keyId = "missing-key";

        when(jpaRepository.findByKeyId(keyId))
                .thenReturn(Optional.empty());


        // Act

        Optional<ClientPublicKeyAuthentication> result =
                adapter.findByKeyId(keyId);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findByKeyId(keyId);
        verifyNoInteractions(mapper);
    }


    @Test
    void findByKeyId_shouldPropagateException_whenMappingFails() {

        // Arrange

        String keyId = "key-123";

        when(jpaRepository.findByKeyId(keyId))
                .thenReturn(Optional.of(authenticationEntity));

        RuntimeException exception = new RuntimeException("Mapping failure");

        when(mapper.toDomain(authenticationEntity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByKeyId(keyId)
        );

        assertSame(exception, thrown);
    }


    // ---------------------------------------------------------
    // EXISTS BY CLIENT AUTHENTICATION ID
    // ---------------------------------------------------------

    @Test
    void existsByClientAuthenticationId_shouldReturnTrue_whenExists() {

        // Arrange

        when(jpaRepository.existsByClientAuthenticationId(clientAuthenticationId))
                .thenReturn(true);


        // Act

        boolean result = adapter.existsByClientAuthenticationId(clientAuthenticationId);


        // Assert

        assertTrue(result);

        verify(jpaRepository).existsByClientAuthenticationId(clientAuthenticationId);
    }


    @Test
    void existsByClientAuthenticationId_shouldReturnFalse_whenNotExists() {

        // Arrange

        when(jpaRepository.existsByClientAuthenticationId(clientAuthenticationId))
                .thenReturn(false);


        // Act

        boolean result = adapter.existsByClientAuthenticationId(clientAuthenticationId);


        // Assert

        assertFalse(result);

        verify(jpaRepository).existsByClientAuthenticationId(clientAuthenticationId);
    }


    // ---------------------------------------------------------
    // EXISTS BY KEY ID
    // ---------------------------------------------------------

    @Test
    void existsByKeyId_shouldReturnTrue_whenExists() {

        // Arrange

        String keyId = "key-123";

        when(jpaRepository.existsByKeyId(keyId))
                .thenReturn(true);


        // Act

        boolean result = adapter.existsByKeyId(keyId);


        // Assert

        assertTrue(result);

        verify(jpaRepository).existsByKeyId(keyId);
    }


    @Test
    void existsByKeyId_shouldReturnFalse_whenNotExists() {

        // Arrange

        String keyId = "missing-key";

        when(jpaRepository.existsByKeyId(keyId))
                .thenReturn(false);


        // Act

        boolean result = adapter.existsByKeyId(keyId);


        // Assert

        assertFalse(result);

        verify(jpaRepository).existsByKeyId(keyId);
    }


    // ---------------------------------------------------------
    // DELETE BY CLIENT AUTHENTICATION ID
    // ---------------------------------------------------------

    @Test
    void deleteByClientAuthenticationId_shouldDelegateDeletion() {

        // Act

        assertDoesNotThrow(
                () -> adapter.deleteByClientAuthenticationId(clientAuthenticationId)
        );


        // Assert

        verify(jpaRepository)
                .deleteByClientAuthenticationId(clientAuthenticationId);
    }


    @Test
    void deleteByClientAuthenticationId_shouldPropagateException_whenDeletionFails() {

        // Arrange

        RuntimeException exception = new RuntimeException("Deletion failure");

        when(jpaRepository.deleteByClientAuthenticationId(clientAuthenticationId))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteByClientAuthenticationId(clientAuthenticationId)
        );

        assertSame(exception, thrown);
    }

}
