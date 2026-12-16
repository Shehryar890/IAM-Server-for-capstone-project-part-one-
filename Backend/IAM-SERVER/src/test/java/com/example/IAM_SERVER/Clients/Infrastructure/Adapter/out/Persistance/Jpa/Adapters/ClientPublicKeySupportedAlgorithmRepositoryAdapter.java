package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientPublicKeySupportedAlgorithmJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientPublicKeySupportedAlgorithmMapper;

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
class ClientPublicKeySupportedAlgorithmRepositoryAdapterTest {

    @Mock
    private ClientPublicKeySupportedAlgorithmJpaRepository jpaRepository;

    @Mock
    private ClientPublicKeySupportedAlgorithmMapper mapper;

    @InjectMocks
    private ClientPublicKeySupportedAlgorithmRepositoryAdapter adapter;


    // ---------------------------------------------------------
    // FIND BY ID
    // ---------------------------------------------------------

    @Test
    void findById_shouldReturnMappedDomainObject_whenRecordExists() {

        // Arrange

        UUID id = UUID.randomUUID();

        ClientPublicKeySupportedAlgorithmEntity entity =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithm domainObject =
                mock(ClientPublicKeySupportedAlgorithm.class);

        when(jpaRepository.findById(id))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(domainObject);


        // Act

        Optional<ClientPublicKeySupportedAlgorithm> result =
                adapter.findById(id);


        // Assert

        assertTrue(result.isPresent());
        assertSame(domainObject, result.get());

        verify(jpaRepository).findById(id);
        verify(mapper).toDomain(entity);

    }


    @Test
    void findById_shouldReturnEmpty_whenRecordDoesNotExist() {

        // Arrange

        UUID id = UUID.randomUUID();

        when(jpaRepository.findById(id))
                .thenReturn(Optional.empty());


        // Act

        Optional<ClientPublicKeySupportedAlgorithm> result =
                adapter.findById(id);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findById(id);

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

        ClientPublicKeySupportedAlgorithmEntity entity =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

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


    // ---------------------------------------------------------
    // FIND BY CODE
    // ---------------------------------------------------------

    @Test
    void findByCode_shouldReturnMappedDomainObject_whenRecordExists() {

        // Arrange

        String code = "RS256";

        ClientPublicKeySupportedAlgorithmEntity entity =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithm domainObject =
                mock(ClientPublicKeySupportedAlgorithm.class);

        when(jpaRepository.findByCode(code))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(domainObject);


        // Act

        Optional<ClientPublicKeySupportedAlgorithm> result =
                adapter.findByCode(code);


        // Assert

        assertTrue(result.isPresent());
        assertSame(domainObject, result.get());

        verify(jpaRepository).findByCode(code);
        verify(mapper).toDomain(entity);

    }


    @Test
    void findByCode_shouldReturnEmpty_whenRecordDoesNotExist() {

        // Arrange

        String code = "UNKNOWN";

        when(jpaRepository.findByCode(code))
                .thenReturn(Optional.empty());


        // Act

        Optional<ClientPublicKeySupportedAlgorithm> result =
                adapter.findByCode(code);


        // Assert

        assertTrue(result.isEmpty());

        verify(jpaRepository).findByCode(code);

        verifyNoInteractions(mapper);

    }


    @Test
    void findByCode_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        String code = "RS256";

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findByCode(code))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByCode(code)
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);

    }


    @Test
    void findByCode_shouldPropagateException_whenMappingFails() {

        // Arrange

        String code = "RS256";

        ClientPublicKeySupportedAlgorithmEntity entity =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findByCode(code))
                .thenReturn(Optional.of(entity));

        when(mapper.toDomain(entity))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findByCode(code)
        );

        assertSame(exception, thrown);

    }


    // ---------------------------------------------------------
    // FIND ALL
    // ---------------------------------------------------------

    @Test
    void findAll_shouldReturnAllMappedDomainObjects_whenRecordsExist() {

        // Arrange

        ClientPublicKeySupportedAlgorithmEntity entity1 =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithmEntity entity2 =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithmEntity entity3 =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithm domain1 =
                mock(ClientPublicKeySupportedAlgorithm.class);

        ClientPublicKeySupportedAlgorithm domain2 =
                mock(ClientPublicKeySupportedAlgorithm.class);

        ClientPublicKeySupportedAlgorithm domain3 =
                mock(ClientPublicKeySupportedAlgorithm.class);

        when(jpaRepository.findAllSupportedAlgorithms())
                .thenReturn(List.of(entity1, entity2, entity3));

        when(mapper.toDomain(entity1)).thenReturn(domain1);
        when(mapper.toDomain(entity2)).thenReturn(domain2);
        when(mapper.toDomain(entity3)).thenReturn(domain3);


        // Act

        List<ClientPublicKeySupportedAlgorithm> result =
                adapter.findAll();


        // Assert

        assertEquals(3, result.size());

        assertSame(domain1, result.get(0));
        assertSame(domain2, result.get(1));
        assertSame(domain3, result.get(2));

        verify(jpaRepository).findAllSupportedAlgorithms();

        verify(mapper).toDomain(entity1);
        verify(mapper).toDomain(entity2);
        verify(mapper).toDomain(entity3);

    }


    @Test
    void findAll_shouldReturnEmptyList_whenNoRecordsExist() {

        // Arrange

        when(jpaRepository.findAllSupportedAlgorithms())
                .thenReturn(List.of());


        // Act

        List<ClientPublicKeySupportedAlgorithm> result =
                adapter.findAll();


        // Assert

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(jpaRepository).findAllSupportedAlgorithms();

        verifyNoInteractions(mapper);

    }


    @Test
    void findAll_shouldReturnSingleMappedObject_whenOneRecordExists() {

        // Arrange

        ClientPublicKeySupportedAlgorithmEntity entity =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithm domainObject =
                mock(ClientPublicKeySupportedAlgorithm.class);

        when(jpaRepository.findAllSupportedAlgorithms())
                .thenReturn(List.of(entity));

        when(mapper.toDomain(entity))
                .thenReturn(domainObject);


        // Act

        List<ClientPublicKeySupportedAlgorithm> result =
                adapter.findAll();


        // Assert

        assertEquals(1, result.size());
        assertSame(domainObject, result.get(0));

        verify(mapper).toDomain(entity);

    }


    @Test
    void findAll_shouldPropagateException_whenRepositoryFails() {

        // Arrange

        RuntimeException exception =
                new RuntimeException("Database failure");

        when(jpaRepository.findAllSupportedAlgorithms())
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAll()
        );

        assertSame(exception, thrown);

        verifyNoInteractions(mapper);

    }


    @Test
    void findAll_shouldPropagateException_whenMappingAnyEntityFails() {

        // Arrange

        ClientPublicKeySupportedAlgorithmEntity entity1 =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithmEntity entity2 =
                mock(ClientPublicKeySupportedAlgorithmEntity.class);

        ClientPublicKeySupportedAlgorithm domain1 =
                mock(ClientPublicKeySupportedAlgorithm.class);

        RuntimeException exception =
                new RuntimeException("Mapping failure");

        when(jpaRepository.findAllSupportedAlgorithms())
                .thenReturn(List.of(entity1, entity2));

        when(mapper.toDomain(entity1))
                .thenReturn(domain1);

        when(mapper.toDomain(entity2))
                .thenThrow(exception);


        // Act & Assert

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> adapter.findAll()
        );

        assertSame(exception, thrown);

        verify(mapper).toDomain(entity1);
        verify(mapper).toDomain(entity2);

    }

}