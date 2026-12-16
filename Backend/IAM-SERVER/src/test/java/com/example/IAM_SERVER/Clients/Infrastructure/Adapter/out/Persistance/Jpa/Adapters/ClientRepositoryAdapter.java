package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.Client;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientMapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ClientRepositoryAdapterTest {

    @Mock
    private ClientJpaRepository jpaRepository;

    @Mock
    private ClientMapper mapper;

    @InjectMocks
    private ClientRepositoryAdapter adapter;


    // =========================================================
    // SAVE
    // =========================================================

    @Test
    void save_shouldReturnSavedDomainObject_whenPersistenceSucceeds() {

        // Arrange

        Client client = mock(Client.class);

        ClientEntity entity = mock(ClientEntity.class);

        Client savedClient = mock(Client.class);

        when(mapper.toEntity(client))
                .thenReturn(entity);

        when(jpaRepository.saveAndFlush(entity))
                .thenReturn(entity);

        when(mapper.toDomain(entity))
                .thenReturn(savedClient);


        // Act

        Client result = adapter.save(client);


        // Assert

        assertSame(savedClient, result);

        verify(mapper).toEntity(client);

        verify(jpaRepository).saveAndFlush(entity);

        verify(mapper).toDomain(entity);

    }


    @Test
    void save_shouldPropagateException_whenDomainToEntityMappingFails() {

        // Arrange

        Client client = mock(Client.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(mapper.toEntity(client))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(client)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(jpaRepository);

    }


    @Test
    void save_shouldPropagateException_whenDatabaseSaveFails() {

        // Arrange

        Client client = mock(Client.class);

        ClientEntity entity = mock(ClientEntity.class);

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(mapper.toEntity(client))
                .thenReturn(entity);

        when(jpaRepository.saveAndFlush(entity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(client)
        );

        assertSame(exception, thrown);

        verify(mapper, never()).toDomain(any());

    }


    @Test
    void save_shouldPropagateException_whenEntityToDomainMappingFails() {

        // Arrange

        Client client = mock(Client.class);

        ClientEntity entity = mock(ClientEntity.class);

        RuntimeException exception =
                new RuntimeException("Domain mapping failure");

        when(mapper.toEntity(client))
                .thenReturn(entity);

        when(jpaRepository.saveAndFlush(entity))
                .thenReturn(entity);

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.save(client)
        );

        assertSame(exception, thrown);

        verify(jpaRepository).saveAndFlush(entity);

    }


    // =========================================================
    // FIND BY ID
    // =========================================================

    @Test
    void findById_shouldReturnMappedClient_whenRecordExists() {

        // Arrange

        UUID id = UUID.randomUUID();

        ClientEntity entity = mock(ClientEntity.class);

        Client client = mock(Client.class);

        when(jpaRepository.findClientById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(client);


        // Act

        Optional<Client> result = adapter.findById(id);


        // Assert

        assertTrue(result.isPresent());
        assertSame(client, result.get());

        verify(jpaRepository).findClientById(id);
        verify(mapper).toDomain(entity);

    }


    @Test
    void findById_shouldReturnEmpty_whenClientDoesNotExist() {

        // Arrange

        UUID id = UUID.randomUUID();

        when(jpaRepository.findClientById(id))
                .thenReturn(Optional.empty());


        // Act

        Optional<Client> result = adapter.findById(id);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findClientById(id);

        verifyNoInteractions(mapper);

    }


    @Test
    void findById_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findClientById(id))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);

    }


    @Test
    void findById_shouldPropagateException_whenMappingFails() {

        // Arrange

        UUID id = UUID.randomUUID();

        ClientEntity entity = mock(ClientEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findClientById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );

        assertSame(exception, thrown);

    }


    // =========================================================
    // FIND BY REALM ID AND CLIENT ID
    // =========================================================

    @Test
    void findByRealmIdAndClientId_shouldReturnMappedClient_whenRecordExists() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "iam-client-123";

        ClientEntity entity = mock(ClientEntity.class);

        Client client = mock(Client.class);

        when(jpaRepository.findClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(client);


        // Act

        Optional<Client> result =
                adapter.findByRealmIdAndClientId(realmId, clientId);


        // Assert

        assertTrue(result.isPresent());
        assertSame(client, result.get());

        verify(jpaRepository)
                .findClientByRealmIdAndClientId(realmId, clientId);

        verify(mapper).toDomain(entity);

    }


    @Test
    void findByRealmIdAndClientId_shouldReturnEmpty_whenClientDoesNotExist() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "missing-client";

        when(jpaRepository.findClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenReturn(Optional.empty());


        // Act

        Optional<Client> result =
                adapter.findByRealmIdAndClientId(realmId, clientId);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository)
                .findClientByRealmIdAndClientId(realmId, clientId);

        verifyNoInteractions(mapper);

    }


    @Test
    void findByRealmIdAndClientId_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "iam-client-123";

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByRealmIdAndClientId(realmId, clientId)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);

    }


    @Test
    void findByRealmIdAndClientId_shouldPropagateException_whenMappingFails() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "iam-client-123";

        ClientEntity entity = mock(ClientEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByRealmIdAndClientId(realmId, clientId)
        );

        assertSame(exception, thrown);

    }


    // =========================================================
    // EXISTS BY REALM ID AND CLIENT ID
    // =========================================================

    @Test
    void existsByRealmIdAndClientId_shouldReturnTrue_whenClientExists() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "iam-client-123";

        when(jpaRepository.existsClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenReturn(true);


        // Act

        boolean result =
                adapter.existsByRealmIdAndClientId(realmId, clientId);


        // Assert

        assertTrue(result);

        verify(jpaRepository)
                .existsClientByRealmIdAndClientId(realmId, clientId);

    }


    @Test
    void existsByRealmIdAndClientId_shouldReturnFalse_whenClientDoesNotExist() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "missing-client";

        when(jpaRepository.existsClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenReturn(false);


        // Act

        boolean result =
                adapter.existsByRealmIdAndClientId(realmId, clientId);


        // Assert

        assertFalse(result);

        verify(jpaRepository)
                .existsClientByRealmIdAndClientId(realmId, clientId);

    }


    @Test
    void existsByRealmIdAndClientId_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        UUID realmId = UUID.randomUUID();

        String clientId = "iam-client-123";

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.existsClientByRealmIdAndClientId(
                realmId,
                clientId
        )).thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.existsByRealmIdAndClientId(realmId, clientId)
        );

        assertSame(exception, thrown);

    }


    // =========================================================
    // DELETE BY ID
    // =========================================================

    @Test
    void deleteById_shouldDelegateDeletionToRepository() {

        // Arrange

        UUID id = UUID.randomUUID();


        // Act

        assertDoesNotThrow(() -> adapter.deleteById(id));


        // Assert

        verify(jpaRepository).deleteById(id);

    }


    @Test
    void deleteById_shouldPropagateException_whenDeletionFails() {

        // Arrange

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Deletion failure");

        doThrow(exception)
                .when(jpaRepository)
                .deleteById(id);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteById(id)
        );

        assertSame(exception, thrown);

    }

}