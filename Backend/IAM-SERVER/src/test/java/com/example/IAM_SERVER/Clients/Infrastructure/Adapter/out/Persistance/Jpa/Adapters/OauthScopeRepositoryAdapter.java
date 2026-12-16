package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.OauthScopeJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.OauthScopeMapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class OauthScopeRepositoryAdapterTest {

    @Mock
    private OauthScopeJpaRepository jpaRepository;

    @Mock
    private OauthScopeMapper mapper;

    @InjectMocks
    private OauthScopeRepositoryAdapter adapter;


    // =========================================================
    // FIND BY ID
    // =========================================================

    @Test
    void findById_shouldReturnMappedOauthScope_whenScopeExists() {

        // Arrange

        UUID id = UUID.randomUUID();

        OauthScopeEntity entity = mock(OauthScopeEntity.class);

        OauthScope oauthScope = mock(OauthScope.class);

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(oauthScope);


        // Act

        Optional<OauthScope> result = adapter.findById(id);


        // Assert

        assertTrue(result.isPresent());
        assertSame(oauthScope, result.get());

        verify(jpaRepository).findById(id);

        verify(mapper).toDomain(entity);

    }


    @Test
    void findById_shouldReturnEmpty_whenScopeDoesNotExist() {

        // Arrange

        UUID id = UUID.randomUUID();

        when(jpaRepository.findById(id))
                .thenReturn(Optional.empty());


        // Act

        Optional<OauthScope> result = adapter.findById(id);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findById(id);

        // Mapper must not execute when no entity exists.
        verifyNoInteractions(mapper);

    }


    @Test
    void findById_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findById(id))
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

        OauthScopeEntity entity = mock(OauthScopeEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findById(id))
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
    // FIND ALL BY IDS
    // =========================================================

    @Test
    void findAllByIds_shouldReturnAllMappedScopes_whenMultipleScopesExist() {

        // Arrange

        UUID firstId = UUID.randomUUID();
        UUID secondId = UUID.randomUUID();

        List<UUID> scopeIds = List.of(firstId, secondId);

        OauthScopeEntity firstEntity = mock(OauthScopeEntity.class);
        OauthScopeEntity secondEntity = mock(OauthScopeEntity.class);

        OauthScope firstScope = mock(OauthScope.class);
        OauthScope secondScope = mock(OauthScope.class);

        when(jpaRepository.findAllById(scopeIds))
                .thenReturn(List.of(firstEntity, secondEntity));

        when(mapper.toDomain(firstEntity))
                .thenReturn(firstScope);

        when(mapper.toDomain(secondEntity))
                .thenReturn(secondScope);


        // Act

        List<OauthScope> result = adapter.findAllByIds(scopeIds);


        // Assert

        assertEquals(2, result.size());

        assertSame(firstScope, result.get(0));
        assertSame(secondScope, result.get(1));

        verify(jpaRepository).findAllById(scopeIds);

        verify(mapper).toDomain(firstEntity);
        verify(mapper).toDomain(secondEntity);

    }


    @Test
    void findAllByIds_shouldReturnSingleMappedScope_whenOneScopeExists() {

        // Arrange

        UUID id = UUID.randomUUID();

        List<UUID> scopeIds = List.of(id);

        OauthScopeEntity entity = mock(OauthScopeEntity.class);

        OauthScope oauthScope = mock(OauthScope.class);

        when(jpaRepository.findAllById(scopeIds))
                .thenReturn(List.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(oauthScope);


        // Act

        List<OauthScope> result = adapter.findAllByIds(scopeIds);


        // Assert

        assertEquals(1, result.size());
        assertSame(oauthScope, result.getFirst());

        verify(jpaRepository).findAllById(scopeIds);
        verify(mapper).toDomain(entity);

    }


    @Test
    void findAllByIds_shouldReturnEmptyList_whenNoScopesExist() {

        // Arrange

        UUID id = UUID.randomUUID();

        List<UUID> scopeIds = List.of(id);

        when(jpaRepository.findAllById(scopeIds))
                .thenReturn(List.of());


        // Act

        List<OauthScope> result = adapter.findAllByIds(scopeIds);


        // Assert

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(jpaRepository).findAllById(scopeIds);

        verifyNoInteractions(mapper);

    }


    @Test
    void findAllByIds_shouldReturnEmptyList_whenInputIsEmpty() {

        // Arrange

        List<UUID> scopeIds = List.of();

        when(jpaRepository.findAllById(scopeIds))
                .thenReturn(List.of());


        // Act

        List<OauthScope> result = adapter.findAllByIds(scopeIds);


        // Assert

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(jpaRepository).findAllById(scopeIds);

        verifyNoInteractions(mapper);

    }


    @Test
    void findAllByIds_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        UUID id = UUID.randomUUID();

        List<UUID> scopeIds = List.of(id);

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findAllById(scopeIds))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByIds(scopeIds)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);

    }


    @Test
    void findAllByIds_shouldPropagateException_whenMappingFails() {

        // Arrange

        UUID firstId = UUID.randomUUID();
        UUID secondId = UUID.randomUUID();

        List<UUID> scopeIds = List.of(firstId, secondId);

        OauthScopeEntity firstEntity = mock(OauthScopeEntity.class);
        OauthScopeEntity secondEntity = mock(OauthScopeEntity.class);

        OauthScope firstScope = mock(OauthScope.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findAllById(scopeIds))
                .thenReturn(List.of(firstEntity, secondEntity));

        when(mapper.toDomain(firstEntity))
                .thenReturn(firstScope);

        when(mapper.toDomain(secondEntity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAllByIds(scopeIds)
        );

        assertSame(exception, thrown);

        verify(mapper).toDomain(firstEntity);
        verify(mapper).toDomain(secondEntity);

    }

}