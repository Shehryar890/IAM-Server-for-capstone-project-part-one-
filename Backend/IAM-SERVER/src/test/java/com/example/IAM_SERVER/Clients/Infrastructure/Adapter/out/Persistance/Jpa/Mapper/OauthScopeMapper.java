package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OauthScopeMapperTest {

    private OauthScopeMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new OauthScopeMapper();
    }

    @Test
    void toDomain_shouldMapAllFields_whenValidEntityIsProvided() {

        // Arrange
        UUID id = UUID.randomUUID();

        String code = "openid";

        String description = "OpenID Connect authentication scope";

        Instant createdAt =
                Instant.parse("2026-01-01T10:00:00Z");

        OauthScopeEntity entity = new OauthScopeEntity();

        entity.setId(id);
        entity.setCode(code);
        entity.setDescription(description);
        entity.setCreatedAt(createdAt);

        // Act
        OauthScope result = mapper.toDomain(entity);

        // Assert
        assertNotNull(result);

        assertEquals(id, result.getId());

        assertEquals(code, result.getCode());

        assertEquals(description, result.getDescription());

        assertEquals(createdAt, result.getCreatedAt());
    }
}