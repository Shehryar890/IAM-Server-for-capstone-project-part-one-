package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.Client;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientMapperTest {

    private final ClientMapper mapper = new ClientMapper();

    // -------------------------------------------------------
    // TO ENTITY
    // -------------------------------------------------------

    @Test
    void toEntity_shouldMapDomainFieldsToEntity_whenValidClientIsProvided() {

        // Arrange
        Client client = mock(Client.class);

        UUID realmId = UUID.randomUUID();
        String clientId = "streaming-platform";
        String name = "Streaming Platform";

        when(client.getRealmId()).thenReturn(realmId);
        when(client.getClientId()).thenReturn(clientId);
        when(client.getName()).thenReturn(name);

        // Act
        ClientEntity result = mapper.toEntity(client);

        // Assert
        assertNotNull(result);

        assertEquals(realmId, result.getRealmId());
        assertEquals(clientId, result.getClientId());
        assertEquals(name, result.getName());
    }

    // -------------------------------------------------------
    // TO DOMAIN
    // -------------------------------------------------------
}