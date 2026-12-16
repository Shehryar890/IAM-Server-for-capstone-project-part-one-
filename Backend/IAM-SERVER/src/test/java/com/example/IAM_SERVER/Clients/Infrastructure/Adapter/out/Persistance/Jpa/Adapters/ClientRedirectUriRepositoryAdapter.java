package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientRedirectUriEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientRedirectUriJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientRedirectUriMapper;

import org.junit.jupiter.api.BeforeEach;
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
class ClientRedirectUriRepositoryAdapterTest {

    @Mock
    private ClientRedirectUriJpaRepository redirectUriJpaRepository;

    @Mock
    private ClientJpaRepository clientJpaRepository;

    @Mock
    private ClientRedirectUriMapper mapper;

    @InjectMocks
    private ClientRedirectUriRepositoryAdapter adapter;

    private UUID clientId;
    private UUID anotherClientId;

    private ClientEntity clientReference;

    private ClientRedirectUri redirectUri1;
    private ClientRedirectUri redirectUri2;

    private ClientRedirectUriEntity entity1;
    private ClientRedirectUriEntity entity2;

    private ClientRedirectUri savedDomain1;
    private ClientRedirectUri savedDomain2;

    @BeforeEach
    void setUp() {

        clientId = UUID.randomUUID();
        anotherClientId = UUID.randomUUID();

        clientReference = mock(ClientEntity.class);

        redirectUri1 = mock(ClientRedirectUri.class);
        redirectUri2 = mock(ClientRedirectUri.class);

        entity1 = mock(ClientRedirectUriEntity.class);
        entity2 = mock(ClientRedirectUriEntity.class);

        savedDomain1 = mock(ClientRedirectUri.class);
        savedDomain2 = mock(ClientRedirectUri.class);
    }


    // =========================================================
    // SAVE ALL
    // =========================================================

    @Test
    void saveAll_shouldReturnEmptyList_whenInputIsNull() {

        List<ClientRedirectUri> result = adapter.saveAll(null);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verifyNoInteractions(
                redirectUriJpaRepository,
                clientJpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldReturnEmptyList_whenInputIsEmpty() {

        List<ClientRedirectUri> result = adapter.saveAll(List.of());

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verifyNoInteractions(
                redirectUriJpaRepository,
                clientJpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldSaveAndReturnDomainObject_whenSingleRedirectUriProvided() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(redirectUri1);

        when(clientJpaRepository.getReferenceById(clientId))
                .thenReturn(clientReference);

        when(mapper.toEntity(redirectUri1, clientReference))
                .thenReturn(entity1);

        when(redirectUriJpaRepository.saveAllAndFlush(List.of(entity1)))
                .thenReturn(List.of(entity1));

        when(mapper.toDomain(entity1))
                .thenReturn(savedDomain1);


        // Act

        List<ClientRedirectUri> result = adapter.saveAll(input);


        // Assert

        assertEquals(1, result.size());
        assertSame(savedDomain1, result.get(0));

        verify(clientJpaRepository).getReferenceById(clientId);

        verify(mapper).toEntity(redirectUri1, clientReference);

        verify(redirectUriJpaRepository)
                .saveAllAndFlush(List.of(entity1));

        verify(mapper).toDomain(entity1);
    }


    @Test
    void saveAll_shouldSaveAndReturnAllDomainObjects_whenMultipleRedirectUrisProvided() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);
        when(redirectUri2.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(
                redirectUri1,
                redirectUri2
        );

        when(clientJpaRepository.getReferenceById(clientId))
                .thenReturn(clientReference);

        when(mapper.toEntity(redirectUri1, clientReference))
                .thenReturn(entity1);

        when(mapper.toEntity(redirectUri2, clientReference))
                .thenReturn(entity2);

        when(redirectUriJpaRepository.saveAllAndFlush(
                List.of(entity1, entity2)
        )).thenReturn(List.of(entity1, entity2));

        when(mapper.toDomain(entity1)).thenReturn(savedDomain1);
        when(mapper.toDomain(entity2)).thenReturn(savedDomain2);


        // Act

        List<ClientRedirectUri> result = adapter.saveAll(input);


        // Assert

        assertEquals(2, result.size());

        assertSame(savedDomain1, result.get(0));
        assertSame(savedDomain2, result.get(1));

        verify(clientJpaRepository, times(1))
                .getReferenceById(clientId);

        verify(mapper).toEntity(redirectUri1, clientReference);
        verify(mapper).toEntity(redirectUri2, clientReference);

        verify(redirectUriJpaRepository)
                .saveAllAndFlush(List.of(entity1, entity2));

        verify(mapper).toDomain(entity1);
        verify(mapper).toDomain(entity2);
    }


    @Test
    void saveAll_shouldThrowException_whenRedirectUrisBelongToDifferentClients() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);
        when(redirectUri2.getClientId()).thenReturn(anotherClientId);

        List<ClientRedirectUri> input = List.of(
                redirectUri1,
                redirectUri2
        );


        // Act & Assert

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> adapter.saveAll(input)
        );

        assertEquals(
                "All redirect URIs must belong to the same client.",
                exception.getMessage()
        );

        verifyNoInteractions(
                redirectUriJpaRepository,
                clientJpaRepository,
                mapper
        );
    }


    @Test
    void saveAll_shouldPropagateException_whenClientReferenceLookupFails() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(redirectUri1);

        RuntimeException exception =
                new RuntimeException("Client reference failure");

        when(clientJpaRepository.getReferenceById(clientId))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(input)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(redirectUriJpaRepository, mapper);
    }


    @Test
    void saveAll_shouldPropagateException_whenDomainToEntityMappingFails() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(redirectUri1);

        when(clientJpaRepository.getReferenceById(clientId))
                .thenReturn(clientReference);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(mapper.toEntity(redirectUri1, clientReference))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(input)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(redirectUriJpaRepository);
    }


    @Test
    void saveAll_shouldPropagateException_whenPersistenceFails() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(redirectUri1);

        when(clientJpaRepository.getReferenceById(clientId))
                .thenReturn(clientReference);

        when(mapper.toEntity(redirectUri1, clientReference))
                .thenReturn(entity1);

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(redirectUriJpaRepository.saveAllAndFlush(List.of(entity1)))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(input)
        );

        assertSame(exception, thrown);

        verify(mapper, never()).toDomain(any());
    }


    @Test
    void saveAll_shouldPropagateException_whenEntityToDomainMappingFails() {

        // Arrange

        when(redirectUri1.getClientId()).thenReturn(clientId);

        List<ClientRedirectUri> input = List.of(redirectUri1);

        when(clientJpaRepository.getReferenceById(clientId))
                .thenReturn(clientReference);

        when(mapper.toEntity(redirectUri1, clientReference))
                .thenReturn(entity1);

        when(redirectUriJpaRepository.saveAllAndFlush(List.of(entity1)))
                .thenReturn(List.of(entity1));

        RuntimeException exception =
                new RuntimeException("Domain mapping failure");

        when(mapper.toDomain(entity1))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.saveAll(input)
        );

        assertSame(exception, thrown);

        verify(redirectUriJpaRepository)
                .saveAllAndFlush(List.of(entity1));
    }


    // =========================================================
    // FIND BY ID
    // =========================================================

    @Test
    void findById_shouldReturnMappedDomainObject_whenRecordExists() {

        UUID id = UUID.randomUUID();

        when(redirectUriJpaRepository.findRedirectUriById(id))
                .thenReturn(Optional.of(entity1));

        when(mapper.toDomain(entity1))
                .thenReturn(savedDomain1);


        Optional<ClientRedirectUri> result = adapter.findById(id);


        assertTrue(result.isPresent());
        assertSame(savedDomain1, result.get());

        verify(redirectUriJpaRepository).findRedirectUriById(id);
        verify(mapper).toDomain(entity1);
    }


    @Test
    void findById_shouldReturnEmpty_whenRecordDoesNotExist() {

        UUID id = UUID.randomUUID();

        when(redirectUriJpaRepository.findRedirectUriById(id))
                .thenReturn(Optional.empty());


        Optional<ClientRedirectUri> result = adapter.findById(id);


        assertTrue(result.isEmpty());

        verifyNoInteractions(mapper);
    }


    @Test
    void findById_shouldPropagateException_whenRepositoryFails() {

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(redirectUriJpaRepository.findRedirectUriById(id))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);
    }


    @Test
    void findById_shouldPropagateException_whenMappingFails() {

        UUID id = UUID.randomUUID();

        when(redirectUriJpaRepository.findRedirectUriById(id))
                .thenReturn(Optional.of(entity1));

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(mapper.toDomain(entity1))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findById(id)
        );

        assertSame(exception, thrown);
    }


    // =========================================================
    // FIND BY CLIENT ID
    // =========================================================

    @Test
    void findByClientId_shouldReturnAllMappedObjects_whenRecordsExist() {

        when(redirectUriJpaRepository.findAllRedirectUrisByClientId(clientId))
                .thenReturn(List.of(entity1, entity2));

        when(mapper.toDomain(entity1)).thenReturn(savedDomain1);
        when(mapper.toDomain(entity2)).thenReturn(savedDomain2);


        List<ClientRedirectUri> result = adapter.findByClientId(clientId);


        assertEquals(2, result.size());

        assertSame(savedDomain1, result.get(0));
        assertSame(savedDomain2, result.get(1));

        verify(redirectUriJpaRepository)
                .findAllRedirectUrisByClientId(clientId);

        verify(mapper).toDomain(entity1);
        verify(mapper).toDomain(entity2);
    }


    @Test
    void findByClientId_shouldReturnEmptyList_whenNoRecordsExist() {

        when(redirectUriJpaRepository.findAllRedirectUrisByClientId(clientId))
                .thenReturn(List.of());


        List<ClientRedirectUri> result = adapter.findByClientId(clientId);


        assertNotNull(result);
        assertTrue(result.isEmpty());

        verifyNoInteractions(mapper);
    }


    @Test
    void findByClientId_shouldPropagateException_whenRepositoryFails() {

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(redirectUriJpaRepository.findAllRedirectUrisByClientId(clientId))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByClientId(clientId)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);
    }


    @Test
    void findByClientId_shouldPropagateException_whenMappingFails() {

        when(redirectUriJpaRepository.findAllRedirectUrisByClientId(clientId))
                .thenReturn(List.of(entity1, entity2));

        when(mapper.toDomain(entity1))
                .thenReturn(savedDomain1);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(mapper.toDomain(entity2))
                .thenThrow(exception);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByClientId(clientId)
        );

        assertSame(exception, thrown);

        verify(mapper).toDomain(entity1);
        verify(mapper).toDomain(entity2);
    }


    // =========================================================
    // EXISTS BY CLIENT ID AND REDIRECT URI
    // =========================================================

    @Test
    void existsByClientIdAndRedirectUri_shouldReturnTrue_whenRedirectUriExists() {

        RedirectUri redirectUri =
                new RedirectUri("https://example.com/callback");

        when(redirectUriJpaRepository.existsRedirectUriForClient(
                clientId,
                redirectUri.value()
        )).thenReturn(true);


        boolean result = adapter.existsByClientIdAndRedirectUri(
                clientId,
                redirectUri
        );


        assertTrue(result);

        verify(redirectUriJpaRepository)
                .existsRedirectUriForClient(clientId, redirectUri.value());
    }


    @Test
    void existsByClientIdAndRedirectUri_shouldReturnFalse_whenRedirectUriDoesNotExist() {

        RedirectUri redirectUri =
                new RedirectUri("https://example.com/callback");

        when(redirectUriJpaRepository.existsRedirectUriForClient(
                clientId,
                redirectUri.value()
        )).thenReturn(false);


        boolean result = adapter.existsByClientIdAndRedirectUri(
                clientId,
                redirectUri
        );


        assertFalse(result);

        verify(redirectUriJpaRepository)
                .existsRedirectUriForClient(clientId, redirectUri.value());
    }


    // =========================================================
    // DELETE BY ID
    // =========================================================

    @Test
    void deleteById_shouldDelegateDeletionToRepository() {

        UUID id = UUID.randomUUID();


        assertDoesNotThrow(() -> adapter.deleteById(id));


        verify(redirectUriJpaRepository)
                .deleteRedirectUriById(id);
    }


    @Test
    void deleteById_shouldPropagateException_whenDeletionFails() {

        UUID id = UUID.randomUUID();

        RuntimeException exception =
                new RuntimeException("Deletion failure");

        doThrow(exception)
                .when(redirectUriJpaRepository)
                .deleteRedirectUriById(id);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteById(id)
        );

        assertSame(exception, thrown);
    }


    // =========================================================
    // DELETE ALL BY CLIENT ID
    // =========================================================

    @Test
    void deleteAllByClientId_shouldDelegateDeletionToRepository() {

        assertDoesNotThrow(() -> adapter.deleteAllByClientId(clientId));


        verify(redirectUriJpaRepository)
                .deleteAllRedirectUrisByClientId(clientId);
    }


    @Test
    void deleteAllByClientId_shouldPropagateException_whenDeletionFails() {

        RuntimeException exception =
                new RuntimeException("Deletion failure");

        doThrow(exception)
                .when(redirectUriJpaRepository)
                .deleteAllRedirectUrisByClientId(clientId);


        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.deleteAllByClientId(clientId)
        );

        assertSame(exception, thrown);
    }

}