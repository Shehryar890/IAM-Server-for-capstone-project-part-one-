package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Generated;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.generator.EventType;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "identity_profile_attribute_validation",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_identity_profile_attribute_validation_attribute_validator",
                columnNames = {"attribute_definition_id", "validator_id"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileAttributeValidationEntity {

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "attribute_validation_id", nullable = false, updatable = false)
    private UUID attributeValidationId;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "attribute_definition_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_identity_profile_attribute_validation_attribute"
            )
    )
    private IdentityProfileAttributeDefinitionEntity attributeDefinition;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns(value = {
            @JoinColumn(
                    name = "validator_id",
                    referencedColumnName = "validator_id",
                    nullable = false
            ),
            @JoinColumn(
                    name = "data_type_id",
                    referencedColumnName = "data_type_id",
                    nullable = false
            )
    }, foreignKey = @ForeignKey(
            name = "fk_identity_profile_attribute_validation_compatibility"
    ))
    private IdentityProfileValidatorDataTypeEntity validatorDataType;

    @Setter
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "configuration", nullable = false, columnDefinition = "JSONB")
    private JsonNode configuration;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
