package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientRedirectUriEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientRedirectUriMapperTest {

    private ClientRedirectUriMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new ClientRedirectUriMapper();
    }

    // ---------------------------------------------------------
    // toEntity()
    // ---------------------------------------------------------

    @Test
    void toEntity_shouldMapAllFields_whenValidDomainObjectIsProvided() {

        // Arrange
        String redirectUriValue =
                "https://example.com/callback";

        RedirectUri redirectUri =
                new RedirectUri(redirectUriValue);

        ClientRedirectUri domain =
                mock(ClientRedirectUri.class);

        ClientEntity clientEntity =
                mock(ClientEntity.class);

        when(domain.getRedirectUri())
                .thenReturn(redirectUri);

        // Act
        ClientRedirectUriEntity result =
                mapper.toEntity(domain, clientEntity);

        // Assert
        assertNotNull(result);

        assertSame(
                clientEntity,
                result.getClient()
        );

        assertEquals(
                redirectUriValue,
                result.getRedirectUri()
        );

        verify(domain).getRedirectUri();
    }

    // ---------------------------------------------------------
    // toDomain()
    // ---------------------------------------------------------

    @Test
    void toDomain_shouldReconstructDomainObject_whenValidEntityIsProvided() {

        // Arrange
        UUID id = UUID.randomUUID();

        UUID clientId = UUID.randomUUID();

        String redirectUriValue =
                "https://example.com/callback";

        Instant createdAt =
                Instant.parse("2026-01-01T10:00:00Z");

        Instant updatedAt =
                Instant.parse("2026-01-02T10:00:00Z");

        ClientRedirectUriEntity entity =
                mock(ClientRedirectUriEntity.class);

        ClientEntity clientEntity =
                mock(ClientEntity.class);

        when(entity.getId())
                .thenReturn(id);

        when(entity.getClient())
                .thenReturn(clientEntity);

        when(clientEntity.getId())
                .thenReturn(clientId);

        when(entity.getRedirectUri())
                .thenReturn(redirectUriValue);

        when(entity.getCreatedAt())
                .thenReturn(createdAt);

        when(entity.getUpdatedAt())
                .thenReturn(updatedAt);

        // Act
        ClientRedirectUri result =
                mapper.toDomain(entity);

        // Assert
        assertNotNull(result);

        assertEquals(id, result.getId());

        assertEquals(clientId, result.getClientId());

        assertEquals(
                redirectUriValue,
                result.getRedirectUri().value()
        );

        assertEquals(createdAt, result.getCreatedAt());

        assertEquals(updatedAt, result.getUpdatedAt());
    }
}