package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects.NormalizedAttributeValue;
import java.time.Instant;
import java.util.UUID;

public final class IdentityProfileUniqueValue {
    private final UUID uniqueValueId;
    private final UUID realmId;
    private final UUID schemaId;
    private final UUID identityId;
    private final UUID attributeDefinitionId;
    private final NormalizedAttributeValue normalizedValue;
    private final Instant createdAt;

    private IdentityProfileUniqueValue(UUID id, UUID realmId, UUID schemaId, UUID identityId,
                                       UUID definitionId, String value, Instant createdAt) {
        this.uniqueValueId = id;
        this.realmId = require(realmId, "realmId");
        this.schemaId = require(schemaId, "schemaId");
        this.identityId = require(identityId, "identityId");
        this.attributeDefinitionId = require(definitionId, "attributeDefinitionId");
        this.normalizedValue = new NormalizedAttributeValue(value);
        this.createdAt = createdAt;
    }
    public static IdentityProfileUniqueValue reconstitute(UUID id, UUID realmId, UUID schemaId,
                                                          UUID identityId, UUID definitionId,
                                                          String value, Instant createdAt) {
        return new IdentityProfileUniqueValue(require(id, "uniqueValueId"), realmId, schemaId, identityId,
                definitionId, value, require(createdAt, "createdAt"));
    }
    public UUID getUniqueValueId() { return uniqueValueId; }
    public UUID getRealmId() { return realmId; }
    public UUID getSchemaId() { return schemaId; }
    public UUID getIdentityId() { return identityId; }
    public UUID getAttributeDefinitionId() { return attributeDefinitionId; }
    public NormalizedAttributeValue getNormalizedValue() { return normalizedValue; }
    public Instant getCreatedAt() { return createdAt; }
    private static <T> T require(T v, String f) { if (v == null) throw new IllegalArgumentException(f + " cannot be null"); return v; }
}
