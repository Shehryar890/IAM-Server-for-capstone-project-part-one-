package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import com.example.IAM_SERVER.Identity.Domain.Model.Enum.IdentityDataType;
import java.time.Instant;
import java.util.UUID;

public final class IdentityProfileDataType {
    private final UUID dataTypeId;
    private IdentityDataType dataTypeKey;
    private String name;
    private String description;
    private boolean enabled;
    private final Instant createdAt;
    private final Instant updatedAt;

    private IdentityProfileDataType(UUID id, String key, String name, String description,
                                    boolean enabled, Instant createdAt, Instant updatedAt) {
        this.dataTypeId = id;
        this.dataTypeKey = IdentityDataType.valueOf(key);
        this.name = text(name, "name");
        this.description = description;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static IdentityProfileDataType reconstitute(UUID id, String key, String name,
                                                       String description, boolean enabled,
                                                       Instant createdAt, Instant updatedAt) {
        return new IdentityProfileDataType(require(id, "dataTypeId"), key, name, description,
                enabled, require(createdAt, "createdAt"), require(updatedAt, "updatedAt"));
    }
    public UUID getDataTypeId() { return dataTypeId; }
    public IdentityDataType getDataTypeKey() { return dataTypeKey; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public boolean isEnabled() { return enabled; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void rename(String name) { this.name = text(name, "name"); }
    public void changeDescription(String description) { this.description = description; }
    public void enable() { enabled = true; }
    public void disable() { enabled = false; }
    private static String text(String v, String f) { if (v == null || v.isBlank()) throw new IllegalArgumentException(f + " cannot be blank"); return v; }
    private static <T> T require(T v, String f) { if (v == null) throw new IllegalArgumentException(f + " cannot be null"); return v; }
}
