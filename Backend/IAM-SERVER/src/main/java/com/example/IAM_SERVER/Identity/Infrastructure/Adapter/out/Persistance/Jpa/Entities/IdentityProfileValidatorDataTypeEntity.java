package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "identity_profile_validator_data_type")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileValidatorDataTypeEntity {

    @EmbeddedId
    private IdentityProfileValidatorDataTypeId id;

    @Setter
    @MapsId("validatorId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "validator_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_identity_profile_validator_data_type_validator"
            )
    )
    private IdentityProfileValidatorEntity validator;

    @Setter
    @MapsId("dataTypeId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "data_type_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_identity_profile_validator_data_type_data_type"
            )
    )
    private IdentityProfileDataTypeEntity dataType;
}
