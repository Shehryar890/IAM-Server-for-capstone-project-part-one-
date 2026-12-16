package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientPublicKeySupportedAlgorithmMapperTest {

    private final ClientPublicKeySupportedAlgorithmMapper mapper =
            new ClientPublicKeySupportedAlgorithmMapper();

    @Test
    void toDomain_shouldMapAllFields_whenValidEntityIsProvided() {

        // Arrange
        UUID id = UUID.randomUUID();

        String code = "RS256";

        String description = "RSA Signature with SHA-256";

        ClientPublicKeySupportedAlgorithmEntity entity =
                new ClientPublicKeySupportedAlgorithmEntity();

        entity.setId(id);
        entity.setCode(code);
        entity.setDescription(description);

        // Act
        ClientPublicKeySupportedAlgorithm result =
                mapper.toDomain(entity);

        // Assert
        assertNotNull(result);

        assertEquals(id, result.getId());

        assertEquals(code, result.getCode());

        assertEquals(description, result.getDescription());
    }
}