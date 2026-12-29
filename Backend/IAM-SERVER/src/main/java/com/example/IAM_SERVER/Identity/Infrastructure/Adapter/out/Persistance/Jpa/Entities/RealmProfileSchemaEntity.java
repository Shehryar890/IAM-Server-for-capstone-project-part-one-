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
        name = "realm_profile_schema",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_realm_profile_schema_realm_id",
                        columnNames = "realm_id"
                ),
                @UniqueConstraint(
                        name = "uk_realm_profile_schema_id_realm",
                        columnNames = {"schema_id", "realm_id"}
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RealmProfileSchemaEntity {

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "schema_id", nullable = false, updatable = false)
    private UUID schemaId;

    @Setter
    @Column(name = "realm_id", nullable = false, updatable = false)
    private UUID realmId;

    @Setter
    @Column(name = "version", nullable = false)
    private int version;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public static RealmProfileSchemaEntity create() {
        return new RealmProfileSchemaEntity();
    }
}
