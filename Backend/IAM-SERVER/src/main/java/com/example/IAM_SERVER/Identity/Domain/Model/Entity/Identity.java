package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects.IdentityEmail;
import com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects.IdentityUsername;
import java.time.Instant;
import java.util.UUID;

public final class Identity {
    private final UUID identityId;
    private final UUID realmId;
    private IdentityUsername username;
    private IdentityEmail email;
    private boolean enabled;
    private final Instant createdAt;
    private final Instant updatedAt;

    private Identity(UUID identityId, UUID realmId, IdentityUsername username, IdentityEmail email,
                     boolean enabled, Instant createdAt, Instant updatedAt) {
        this.identityId = identityId;
        this.realmId = require(realmId, "realmId");
        this.username = require(username, "username");
        this.email = email;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Identity create(UUID realmId, String username, String email) {
        return new Identity(null, realmId, new IdentityUsername(username), new IdentityEmail(email), true, null, null);
    }

    public static Identity reconstitute(UUID identityId, UUID realmId, String username,
                                        String email, boolean enabled,
                                        Instant createdAt, Instant updatedAt) {
        return new Identity(require(identityId, "identityId"), realmId, new IdentityUsername(username), new IdentityEmail(email),
                enabled, require(createdAt, "createdAt"), require(updatedAt, "updatedAt"));
    }

    public UUID getIdentityId() { return identityId; }
    public UUID getRealmId() { return realmId; }
    public IdentityUsername getUsername() { return username; }
    public IdentityEmail getEmail() { return email; }
    public boolean isEnabled() { return enabled; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void changeEmail(String email) { this.email = new IdentityEmail(email); }
    public void enable() { enabled = true; }
    public void disable() { enabled = false; }

    private static <T> T require(T value, String field) {
        if (value == null) throw new IllegalArgumentException(field + " cannot be null");
        return value;
    }
}
