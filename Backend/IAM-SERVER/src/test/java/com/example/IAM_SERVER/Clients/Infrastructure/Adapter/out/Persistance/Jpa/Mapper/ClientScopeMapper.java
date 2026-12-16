package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientScope;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientScopeEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientScopeMapperTest {

    private ClientScopeMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new ClientScopeMapper();
    }

    // ---------------------------------------------------------
    // toEntity()
    // ---------------------------------------------------------

    @Test
    void toEntity_shouldAssignClientAndScopeReferences_whenValidReferencesAreProvided() {

        // Arrange
        ClientScope domain = mock(ClientScope.class);

        ClientEntity client = mock(ClientEntity.class);

        OauthScopeEntity scope = mock(OauthScopeEntity.class);

        // Act
        ClientScopeEntity result =
                mapper.toEntity(domain, client, scope);

        // Assert
        assertNotNull(result);

        assertSame(
                client,
                result.getClient()
        );

        assertSame(
                scope,
                result.getScope()
        );
    }

    // ---------------------------------------------------------
    // toDomain()
    // ---------------------------------------------------------

    @Test
    void toDomain_shouldReconstituteDomainObject_whenValidEntityIsProvided() {

        // Arrange
        UUID id = UUID.randomUUID();

        UUID clientId = UUID.randomUUID();

        UUID scopeId = UUID.randomUUID();

        Instant createdAt =
                Instant.parse("2026-01-01T10:00:00Z");

        ClientScopeEntity entity =
                mock(ClientScopeEntity.class);

        ClientEntity client =
                mock(ClientEntity.class);

        OauthScopeEntity scope =
                mock(OauthScopeEntity.class);

        when(entity.getId())
                .thenReturn(id);

        when(entity.getClient())
                .thenReturn(client);

        when(entity.getScope())
                .thenReturn(scope);

        when(entity.getCreatedAt())
                .thenReturn(createdAt);

        when(client.getId())
                .thenReturn(clientId);

        when(scope.getId())
                .thenReturn(scopeId);

        // Act
        ClientScope result =
                mapper.toDomain(entity);

        // Assert
        assertNotNull(result);

        assertEquals(id, result.getId());

        assertEquals(clientId, result.getClientId());

        assertEquals(scopeId, result.getScopeId());

        assertEquals(createdAt, result.getCreatedAt());
    }
}