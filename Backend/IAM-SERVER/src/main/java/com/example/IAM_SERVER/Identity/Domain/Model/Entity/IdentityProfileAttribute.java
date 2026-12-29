package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects.ProfileAttributeValue;
import java.time.Instant;
import java.util.UUID;

public final class IdentityProfileAttribute {
    private final UUID attributeId;
    private final UUID identityId;
    private final UUID attributeDefinitionId;
    private ProfileAttributeValue attributeValue;
    private final Instant createdAt;
    private final Instant updatedAt;

    private IdentityProfileAttribute(UUID id, UUID identityId, UUID definitionId, String value,
                                     Instant createdAt, Instant updatedAt) {
        this.attributeId = id;
        this.identityId = require(identityId, "identityId");
        this.attributeDefinitionId = require(definitionId, "attributeDefinitionId");
        this.attributeValue = new ProfileAttributeValue(value);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    public static IdentityProfileAttribute reconstitute(UUID id, UUID identityId, UUID definitionId,
                                                        String value, Instant createdAt, Instant updatedAt) {
        return new IdentityProfileAttribute(require(id, "attributeId"), identityId, definitionId, value,
                require(createdAt, "createdAt"), require(updatedAt, "updatedAt"));
    }
    public UUID getAttributeId() { return attributeId; }
    public UUID getIdentityId() { return identityId; }
    public UUID getAttributeDefinitionId() { return attributeDefinitionId; }
    public ProfileAttributeValue getAttributeValue() { return attributeValue; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void changeValue(String value) { attributeValue = new ProfileAttributeValue(value); }
    private static <T> T require(T v, String f) { if (v == null) throw new IllegalArgumentException(f + " cannot be null"); return v; }
}
