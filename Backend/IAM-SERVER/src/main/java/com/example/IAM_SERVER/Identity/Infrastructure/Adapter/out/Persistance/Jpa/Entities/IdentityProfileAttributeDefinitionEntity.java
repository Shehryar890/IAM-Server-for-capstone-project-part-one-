package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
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
        name = "identity_profile_attribute_definition",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_identity_profile_attribute_definition_schema_name",
                        columnNames = {"schema_id", "name"}
                ),
                @UniqueConstraint(
                        name = "uk_identity_profile_attribute_definition_id_schema",
                        columnNames = {"attribute_definition_id", "schema_id"}
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileAttributeDefinitionEntity {

    public static IdentityProfileAttributeDefinitionEntity create() { return new IdentityProfileAttributeDefinitionEntity(); }

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "attribute_definition_id", nullable = false, updatable = false)
    private UUID attributeDefinitionId;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "schema_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_identity_profile_attribute_definition_schema"
            )
    )
    private RealmProfileSchemaEntity schema;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "data_type_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_identity_profile_attribute_definition_data_type"
            )
    )
    private IdentityProfileDataTypeEntity dataType;

    @Setter
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Setter
    @Column(name = "required", nullable = false)
    private boolean required;

    @Setter
    @Column(name = "unique_value", nullable = false)
    private boolean uniqueValue;

    @Setter
    @Column(name = "editable_by", nullable = false, length = 20)
    private String editableBy;

    @Version
    @Column(name = "version", nullable = false)
    private long version;


    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
