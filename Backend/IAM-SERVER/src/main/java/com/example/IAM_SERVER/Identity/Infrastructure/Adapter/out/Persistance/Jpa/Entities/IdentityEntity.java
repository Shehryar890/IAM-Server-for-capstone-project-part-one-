package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "identity",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_identity_realm_username",
                        columnNames = {"realm_id", "username"}
                ),
                @UniqueConstraint(
                        name = "uk_identity_id_realm",
                        columnNames = {"identity_id", "realm_id"}
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityEntity {

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "identity_id", nullable = false, updatable = false)
    private UUID identityId;

    @Setter
    @Column(name = "realm_id", nullable = false, updatable = false)
    private UUID realmId;

    @Setter
    @Column(name = "username", nullable = false, length = 150)
    private String username;

    @Setter
    @Column(name = "email", length = 254)
    private String email;

    @Setter
    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public static IdentityEntity create() {
        return new IdentityEntity();
    }
}
