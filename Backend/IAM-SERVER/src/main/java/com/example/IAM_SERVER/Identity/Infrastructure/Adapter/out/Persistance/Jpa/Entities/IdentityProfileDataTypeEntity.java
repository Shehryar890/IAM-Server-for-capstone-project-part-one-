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
        name = "identity_profile_data_type",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_identity_profile_data_type_key",
                        columnNames = "data_type_key"
                ),
                @UniqueConstraint(
                        name = "uk_identity_profile_data_type_name",
                        columnNames = "name"
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileDataTypeEntity {

    public static IdentityProfileDataTypeEntity create() { return new IdentityProfileDataTypeEntity(); }

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "data_type_id", nullable = false, updatable = false)
    private UUID dataTypeId;

    @Setter
    @Column(name = "data_type_key", nullable = false, length = 30)
    private String dataTypeKey;

    @Setter
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Setter
    @Column(name = "description", length = 500)
    private String description;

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
}
