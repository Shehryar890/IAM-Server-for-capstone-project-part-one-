package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import java.time.Instant;
import java.util.UUID;

public final class RealmProfileSchema {
    private final UUID schemaId;
    private final UUID realmId;
    private int version;
    private final Instant createdAt;
    private final Instant updatedAt;

    private RealmProfileSchema(UUID schemaId, UUID realmId, int version,
                               Instant createdAt, Instant updatedAt) {
        this.schemaId = schemaId;
        this.realmId = require(realmId, "realmId");
        if (version < 1) throw new IllegalArgumentException("version must be at least 1");
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static RealmProfileSchema create(UUID realmId) {
        return new RealmProfileSchema(null, realmId, 1, null, null);
    }

    public static RealmProfileSchema reconstitute(UUID schemaId, UUID realmId, int version,
                                                  Instant createdAt, Instant updatedAt) {
        return new RealmProfileSchema(require(schemaId, "schemaId"), realmId, version,
                require(createdAt, "createdAt"), require(updatedAt, "updatedAt"));
    }

    public UUID getSchemaId() { return schemaId; }
    public UUID getRealmId() { return realmId; }
    public int getVersion() { return version; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void changeVersion(int version) { if (version < 1) throw new IllegalArgumentException("version must be at least 1"); this.version = version; }

    private static <T> T require(T value, String field) { if (value == null) throw new IllegalArgumentException(field + " cannot be null"); return value; }
}
