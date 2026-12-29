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
        name = "identity_profile_unique_value",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_identity_profile_unique_value_identity_definition",
                        columnNames = {"identity_id", "attribute_definition_id"}
                ),
                @UniqueConstraint(
                        name = "uq_identity_profile_unique_value_realm_definition_value",
                        columnNames = {
                                "realm_id",
                                "attribute_definition_id",
                                "normalized_value"
                        }
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileUniqueValueEntity {

    public static IdentityProfileUniqueValueEntity create() { return new IdentityProfileUniqueValueEntity(); }

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "unique_value_id", nullable = false, updatable = false)
    private UUID uniqueValueId;

    @Setter
    @Column(name = "realm_id", nullable = false, updatable = false)
    private UUID realmId;

    @Setter
    @Column(name = "schema_id", nullable = false, updatable = false)
    private UUID schemaId;

    @Setter
    @Column(name = "identity_id", nullable = false, updatable = false)
    private UUID identityId;

    @Setter
    @Column(name = "attribute_definition_id", nullable = false, updatable = false)
    private UUID attributeDefinitionId;

    @Setter
    @Column(name = "normalized_value", nullable = false, columnDefinition = "TEXT")
    private String normalizedValue;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
}
