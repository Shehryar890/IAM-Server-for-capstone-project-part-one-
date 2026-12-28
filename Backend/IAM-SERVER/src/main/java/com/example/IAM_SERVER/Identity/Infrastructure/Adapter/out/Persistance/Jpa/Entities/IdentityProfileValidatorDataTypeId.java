package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class IdentityProfileValidatorDataTypeId implements Serializable {

    @Column(name = "validator_id", nullable = false)
    private UUID validatorId;

    @Column(name = "data_type_id", nullable = false)
    private UUID dataTypeId;

    public IdentityProfileValidatorDataTypeId(
            UUID validatorId,
            UUID dataTypeId
    ) {
        this.validatorId = validatorId;
        this.dataTypeId = dataTypeId;
    }
}
