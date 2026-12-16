package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientScope;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientScopeEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientScopeJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientScopeMapper;

import jakarta.persistence.EntityManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientScopeRepositoryAdapterTest {

    @Mock
    private ClientScopeJpaRepository jpaRepository;

    @Mock
    private ClientScopeMapper mapper;

    @Mock
    private EntityManager entityManager;

    private ClientScopeRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {

        adapter = new ClientScopeRepositoryAdapter(
                jpaRepository,
                mapper
        );

        ReflectionTestUtils.setField(
                adapter,
                "entityManager",
                entityManager
        );
    }


    // =========================================================
    // FIND BY ID
    // =========================================================

    @Test
    void findById_shouldReturnMappedClientScope_whenRecordExists() {

        UUID id = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);
        ClientScope expected = mock(ClientScope.class);

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(expected);


        Optional<ClientScope> result = adapter.findById(id);


        assertTrue(result.isPresent());
        assertSame(expected, result.get());

        verify(jpaRepository).findById(id);
        verify(mapper).toDomain(entity);

        verifyNoInteractions(entityManager);
    }


    @Test
    void findById_shouldReturnEmpty_whenRecordDoesNotExist() {

        UUID id = UUID.randomUUID();

        when(jpaRepository.findById(id))
                .thenReturn(Optional.empty());


        Optional<ClientScope> result = adapter.findById(id);


        assertTrue(result.isEmpty());

        verify(jpaRepository).findById(id);
        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findById_shouldPropagateException_whenRepositoryFails() {

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findById(id))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findById_shouldPropagateException_whenMappingFails() {

        UUID id = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );


        assertSame(exception, thrown);

        verify(jpaRepository).findById(id);
        verifyNoInteractions(entityManager);
    }


    // =========================================================
    // FIND BY CLIENT ID AND SCOPE ID
    // =========================================================

    @Test
    void findByClientIdAndScopeId_shouldReturnMappedClientScope_whenRecordExists() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);
        ClientScope expected = mock(ClientScope.class);

        when(jpaRepository.findByClientIdAndScopeId(clientId, scopeId))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(expected);


        Optional<ClientScope> result =
                adapter.findByClientIdAndScopeId(clientId, scopeId);


        assertTrue(result.isPresent());
        assertSame(expected, result.get());

        verify(jpaRepository)
                .findByClientIdAndScopeId(clientId, scopeId);

        verify(mapper).toDomain(entity);
        verifyNoInteractions(entityManager);
    }


    @Test
    void findByClientIdAndScopeId_shouldReturnEmpty_whenRecordDoesNotExist() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        when(jpaRepository.findByClientIdAndScopeId(clientId, scopeId))
                .thenReturn(Optional.empty());


        Optional<ClientScope> result =
                adapter.findByClientIdAndScopeId(clientId, scopeId);


        assertTrue(result.isEmpty());

        verify(jpaRepository)
                .findByClientIdAndScopeId(clientId, scopeId);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findByClientIdAndScopeId_shouldPropagateException_whenRepositoryFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findByClientIdAndScopeId(clientId, scopeId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByClientIdAndScopeId(clientId, scopeId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findByClientIdAndScopeId_shouldPropagateException_whenMappingFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findByClientIdAndScopeId(clientId, scopeId))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByClientIdAndScopeId(clientId, scopeId)
        );


        assertSame(exception, thrown);

        verify(jpaRepository)
                .findByClientIdAndScopeId(clientId, scopeId);

        verifyNoInteractions(entityManager);
    }


    // =========================================================
    // SAVE ALL
    // =========================================================

    @Test
    void saveAll_shouldReturnEmptyList_whenInputIsNull() {

        List<ClientScope> result = adapter.saveAll(null);


        assertNotNull(result);
        assertTrue(result.isEmpty());

        verifyNoInteractions(
                entityManager,
                jpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldReturnEmptyList_whenInputIsEmpty() {

        List<ClientScope> result = adapter.saveAll(List.of());


        assertNotNull(result);
        assertTrue(result.isEmpty());

        verifyNoInteractions(
                entityManager,
                jpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldSaveAndReturnMappedObject_whenSingleClientScopeProvided() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);
        OauthScopeEntity oauthScopeEntity = mock(OauthScopeEntity.class);

        ClientScopeEntity entity = mock(ClientScopeEntity.class);
        ClientScopeEntity savedEntity = mock(ClientScopeEntity.class);

        ClientScope expected = mock(ClientScope.class);

        List<ClientScopeEntity> entities = List.of(entity);
        List<ClientScopeEntity> savedEntities = List.of(savedEntity);

        when(clientScope.getClientId()).thenReturn(clientId);
        when(clientScope.getScopeId()).thenReturn(scopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, scopeId))
                .thenReturn(oauthScopeEntity);

        when(mapper.toEntity(clientScope, clientEntity, oauthScopeEntity))
                .thenReturn(entity);

        when(jpaRepository.saveAllAndFlush(entities))
                .thenReturn(savedEntities);

        when(mapper.toDomain(savedEntity))
                .thenReturn(expected);


        List<ClientScope> result =
                adapter.saveAll(List.of(clientScope));


        assertEquals(1, result.size());
        assertSame(expected, result.getFirst());

        verify(entityManager)
                .getReference(ClientEntity.class, clientId);

        verify(entityManager)
                .getReference(OauthScopeEntity.class, scopeId);

        verify(mapper)
                .toEntity(clientScope, clientEntity, oauthScopeEntity);

        verify(jpaRepository).saveAllAndFlush(entities);

        verify(mapper).toDomain(savedEntity);
    }


    @Test
    void saveAll_shouldSaveAndReturnAllObjects_whenMultipleClientScopesBelongToSameClient() {

        UUID clientId = UUID.randomUUID();

        UUID firstScopeId = UUID.randomUUID();
        UUID secondScopeId = UUID.randomUUID();

        ClientScope firstScope = mock(ClientScope.class);
        ClientScope secondScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);

        OauthScopeEntity firstOauthScope = mock(OauthScopeEntity.class);
        OauthScopeEntity secondOauthScope = mock(OauthScopeEntity.class);

        ClientScopeEntity firstEntity = mock(ClientScopeEntity.class);
        ClientScopeEntity secondEntity = mock(ClientScopeEntity.class);

        ClientScopeEntity savedFirstEntity = mock(ClientScopeEntity.class);
        ClientScopeEntity savedSecondEntity = mock(ClientScopeEntity.class);

        ClientScope firstExpected = mock(ClientScope.class);
        ClientScope secondExpected = mock(ClientScope.class);

        List<ClientScopeEntity> entities =
                List.of(firstEntity, secondEntity);

        List<ClientScopeEntity> savedEntities =
                List.of(savedFirstEntity, savedSecondEntity);

        when(firstScope.getClientId()).thenReturn(clientId);
        when(secondScope.getClientId()).thenReturn(clientId);

        when(firstScope.getScopeId()).thenReturn(firstScopeId);
        when(secondScope.getScopeId()).thenReturn(secondScopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, firstScopeId))
                .thenReturn(firstOauthScope);

        when(entityManager.getReference(OauthScopeEntity.class, secondScopeId))
                .thenReturn(secondOauthScope);

        when(mapper.toEntity(firstScope, clientEntity, firstOauthScope))
                .thenReturn(firstEntity);

        when(mapper.toEntity(secondScope, clientEntity, secondOauthScope))
                .thenReturn(secondEntity);

        when(jpaRepository.saveAllAndFlush(entities))
                .thenReturn(savedEntities);

        when(mapper.toDomain(savedFirstEntity))
                .thenReturn(firstExpected);

        when(mapper.toDomain(savedSecondEntity))
                .thenReturn(secondExpected);


        List<ClientScope> result = adapter.saveAll(
                List.of(firstScope, secondScope)
        );


        assertEquals(2, result.size());

        assertSame(firstExpected, result.get(0));
        assertSame(secondExpected, result.get(1));

        verify(entityManager, times(1))
                .getReference(ClientEntity.class, clientId);

        verify(entityManager)
                .getReference(OauthScopeEntity.class, firstScopeId);

        verify(entityManager)
                .getReference(OauthScopeEntity.class, secondScopeId);

        verify(mapper)
                .toEntity(firstScope, clientEntity, firstOauthScope);

        verify(mapper)
                .toEntity(secondScope, clientEntity, secondOauthScope);

        verify(jpaRepository).saveAllAndFlush(entities);

        verify(mapper).toDomain(savedFirstEntity);
        verify(mapper).toDomain(savedSecondEntity);
    }


    @Test
    void saveAll_shouldThrowException_whenClientScopesBelongToDifferentClients() {

        UUID firstClientId = UUID.randomUUID();
        UUID secondClientId = UUID.randomUUID();

        ClientScope firstScope = mock(ClientScope.class);
        ClientScope secondScope = mock(ClientScope.class);

        when(firstScope.getClientId()).thenReturn(firstClientId);
        when(secondScope.getClientId()).thenReturn(secondClientId);


        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> adapter.saveAll(List.of(firstScope, secondScope))
        );


        assertEquals(
                "All client scopes must belong to the same client.",
                thrown.getMessage()
        );

        verifyNoInteractions(
                entityManager,
                jpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldPropagateException_whenClientReferenceLookupFails() {

        UUID clientId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        RuntimeException exception =
                new RuntimeException("Client reference failure");

        when(clientScope.getClientId()).thenReturn(clientId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(List.of(clientScope))
        );


        assertSame(exception, thrown);

        verify(entityManager)
                .getReference(ClientEntity.class, clientId);

        verify(entityManager, never())
                .getReference(eq(OauthScopeEntity.class), any());

        verifyNoInteractions(jpaRepository, mapper);
    }


    @Test
    void saveAll_shouldPropagateException_whenOauthScopeReferenceLookupFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);

        RuntimeException exception =
                new RuntimeException("OAuth scope reference failure");

        when(clientScope.getClientId()).thenReturn(clientId);
        when(clientScope.getScopeId()).thenReturn(scopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, scopeId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(List.of(clientScope))
        );


        assertSame(exception, thrown);

        verify(entityManager)
                .getReference(ClientEntity.class, clientId);

        verify(entityManager)
                .getReference(OauthScopeEntity.class, scopeId);

        verifyNoInteractions(jpaRepository, mapper);
    }


    @Test
    void saveAll_shouldPropagateException_whenDomainToEntityMappingFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);
        OauthScopeEntity oauthScopeEntity = mock(OauthScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(clientScope.getClientId()).thenReturn(clientId);
        when(clientScope.getScopeId()).thenReturn(scopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, scopeId))
                .thenReturn(oauthScopeEntity);

        when(mapper.toEntity(clientScope, clientEntity, oauthScopeEntity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(List.of(clientScope))
        );


        assertSame(exception, thrown);

        verify(jpaRepository, never()).saveAllAndFlush(anyList());
        verify(mapper, never()).toDomain(any());
    }


    @Test
    void saveAll_shouldPropagateException_whenDatabasePersistenceFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);
        OauthScopeEntity oauthScopeEntity = mock(OauthScopeEntity.class);

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        List<ClientScopeEntity> entities = List.of(entity);

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(clientScope.getClientId()).thenReturn(clientId);
        when(clientScope.getScopeId()).thenReturn(scopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, scopeId))
                .thenReturn(oauthScopeEntity);

        when(mapper.toEntity(clientScope, clientEntity, oauthScopeEntity))
                .thenReturn(entity);

        when(jpaRepository.saveAllAndFlush(entities))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(List.of(clientScope))
        );


        assertSame(exception, thrown);

        verify(mapper, never()).toDomain(any());
    }


    @Test
    void saveAll_shouldPropagateException_whenEntityToDomainMappingFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        ClientScope clientScope = mock(ClientScope.class);

        ClientEntity clientEntity = mock(ClientEntity.class);
        OauthScopeEntity oauthScopeEntity = mock(OauthScopeEntity.class);

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        List<ClientScopeEntity> entities = List.of(entity);

        RuntimeException exception =
                new RuntimeException("Domain mapping failure");

        when(clientScope.getClientId()).thenReturn(clientId);
        when(clientScope.getScopeId()).thenReturn(scopeId);

        when(entityManager.getReference(ClientEntity.class, clientId))
                .thenReturn(clientEntity);

        when(entityManager.getReference(OauthScopeEntity.class, scopeId))
                .thenReturn(oauthScopeEntity);

        when(mapper.toEntity(clientScope, clientEntity, oauthScopeEntity))
                .thenReturn(entity);

        when(jpaRepository.saveAllAndFlush(entities))
                .thenReturn(entities);

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(List.of(clientScope))
        );


        assertSame(exception, thrown);

        verify(jpaRepository).saveAllAndFlush(entities);
        verify(mapper).toDomain(entity);
    }


    // =========================================================
    // FIND ALL BY CLIENT ID
    // =========================================================

    @Test
    void findAllByClientId_shouldReturnAllMappedObjects_whenRecordsExist() {

        UUID clientId = UUID.randomUUID();

        ClientScopeEntity firstEntity = mock(ClientScopeEntity.class);
        ClientScopeEntity secondEntity = mock(ClientScopeEntity.class);

        ClientScope firstExpected = mock(ClientScope.class);
        ClientScope secondExpected = mock(ClientScope.class);

        when(jpaRepository.findAllByClientId(clientId))
                .thenReturn(List.of(firstEntity, secondEntity));

        when(mapper.toDomain(firstEntity))
                .thenReturn(firstExpected);

        when(mapper.toDomain(secondEntity))
                .thenReturn(secondExpected);


        List<ClientScope> result = adapter.findAllByClientId(clientId);


        assertEquals(2, result.size());

        assertSame(firstExpected, result.get(0));
        assertSame(secondExpected, result.get(1));

        verify(jpaRepository).findAllByClientId(clientId);

        verify(mapper).toDomain(firstEntity);
        verify(mapper).toDomain(secondEntity);

        verifyNoInteractions(entityManager);
    }


    @Test
    void findAllByClientId_shouldReturnEmptyList_whenNoRecordsExist() {

        UUID clientId = UUID.randomUUID();

        when(jpaRepository.findAllByClientId(clientId))
                .thenReturn(List.of());


        List<ClientScope> result = adapter.findAllByClientId(clientId);


        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(jpaRepository).findAllByClientId(clientId);
        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findAllByClientId_shouldPropagateException_whenRepositoryFails() {

        UUID clientId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findAllByClientId(clientId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByClientId(clientId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findAllByClientId_shouldPropagateException_whenMappingFails() {

        UUID clientId = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findAllByClientId(clientId))
                .thenReturn(List.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByClientId(clientId)
        );


        assertSame(exception, thrown);

        verify(jpaRepository).findAllByClientId(clientId);
        verifyNoInteractions(entityManager);
    }


    // =========================================================
    // FIND ALL BY SCOPE ID
    // =========================================================

    @Test
    void findAllByScopeId_shouldReturnAllMappedObjects_whenRecordsExist() {

        UUID scopeId = UUID.randomUUID();

        ClientScopeEntity firstEntity = mock(ClientScopeEntity.class);
        ClientScopeEntity secondEntity = mock(ClientScopeEntity.class);

        ClientScope firstExpected = mock(ClientScope.class);
        ClientScope secondExpected = mock(ClientScope.class);

        when(jpaRepository.findAllByScopeId(scopeId))
                .thenReturn(List.of(firstEntity, secondEntity));

        when(mapper.toDomain(firstEntity))
                .thenReturn(firstExpected);

        when(mapper.toDomain(secondEntity))
                .thenReturn(secondExpected);


        List<ClientScope> result = adapter.findAllByScopeId(scopeId);


        assertEquals(2, result.size());

        assertSame(firstExpected, result.get(0));
        assertSame(secondExpected, result.get(1));

        verify(jpaRepository).findAllByScopeId(scopeId);

        verify(mapper).toDomain(firstEntity);
        verify(mapper).toDomain(secondEntity);

        verifyNoInteractions(entityManager);
    }


    @Test
    void findAllByScopeId_shouldReturnEmptyList_whenNoRecordsExist() {

        UUID scopeId = UUID.randomUUID();

        when(jpaRepository.findAllByScopeId(scopeId))
                .thenReturn(List.of());


        List<ClientScope> result = adapter.findAllByScopeId(scopeId);


        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(jpaRepository).findAllByScopeId(scopeId);
        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findAllByScopeId_shouldPropagateException_whenRepositoryFails() {

        UUID scopeId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findAllByScopeId(scopeId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByScopeId(scopeId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void findAllByScopeId_shouldPropagateException_whenMappingFails() {

        UUID scopeId = UUID.randomUUID();

        ClientScopeEntity entity = mock(ClientScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findAllByScopeId(scopeId))
                .thenReturn(List.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByScopeId(scopeId)
        );


        assertSame(exception, thrown);

        verify(jpaRepository).findAllByScopeId(scopeId);
        verifyNoInteractions(entityManager);
    }


    // =========================================================
    // EXISTS BY CLIENT ID AND SCOPE ID
    // =========================================================

    @Test
    void existsByClientIdAndScopeId_shouldReturnTrue_whenRelationshipExists() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        when(jpaRepository.existsByClientIdAndScopeId(clientId, scopeId))
                .thenReturn(true);


        boolean result =
                adapter.existsByClientIdAndScopeId(clientId, scopeId);


        assertTrue(result);

        verify(jpaRepository)
                .existsByClientIdAndScopeId(clientId, scopeId);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void existsByClientIdAndScopeId_shouldReturnFalse_whenRelationshipDoesNotExist() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        when(jpaRepository.existsByClientIdAndScopeId(clientId, scopeId))
                .thenReturn(false);


        boolean result =
                adapter.existsByClientIdAndScopeId(clientId, scopeId);


        assertFalse(result);

        verify(jpaRepository)
                .existsByClientIdAndScopeId(clientId, scopeId);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void existsByClientIdAndScopeId_shouldPropagateException_whenRepositoryFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.existsByClientIdAndScopeId(clientId, scopeId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.existsByClientIdAndScopeId(clientId, scopeId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    // =========================================================
    // DELETE BY CLIENT ID AND SCOPE ID
    // =========================================================

    @Test
    void deleteByClientIdAndScopeId_shouldDelegateDeletionToRepository() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();


        assertDoesNotThrow(
                () -> adapter.deleteByClientIdAndScopeId(clientId, scopeId)
        );


        verify(jpaRepository)
                .deleteByClientIdAndScopeId(clientId, scopeId);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void deleteByClientIdAndScopeId_shouldPropagateException_whenRepositoryFails() {

        UUID clientId = UUID.randomUUID();
        UUID scopeId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Deletion failure");

        doThrow(exception)
                .when(jpaRepository)
                .deleteByClientIdAndScopeId(clientId, scopeId);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteByClientIdAndScopeId(clientId, scopeId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }


    // =========================================================
    // DELETE ALL BY CLIENT ID
    // =========================================================

    @Test
    void deleteAllByClientId_shouldDelegateDeletionToRepository() {

        UUID clientId = UUID.randomUUID();


        assertDoesNotThrow(
                () -> adapter.deleteAllByClientId(clientId)
        );


        verify(jpaRepository).deleteAllByClientId(clientId);

        verifyNoInteractions(mapper, entityManager);
    }


    @Test
    void deleteAllByClientId_shouldPropagateException_whenRepositoryFails() {

        UUID clientId = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Deletion failure");

        doThrow(exception)
                .when(jpaRepository)
                .deleteAllByClientId(clientId);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteAllByClientId(clientId)
        );


        assertSame(exception, thrown);

        verifyNoInteractions(mapper, entityManager);
    }

}
