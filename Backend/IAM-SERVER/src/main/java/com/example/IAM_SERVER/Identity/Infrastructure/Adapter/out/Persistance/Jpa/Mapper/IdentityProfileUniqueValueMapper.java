package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileUniqueValue;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileUniqueValueEntity;
import org.springframework.stereotype.Component;

@Component
public class IdentityProfileUniqueValueMapper {
    public IdentityProfileUniqueValueEntity toEntity(IdentityProfileUniqueValue domain) {
        IdentityProfileUniqueValueEntity entity = IdentityProfileUniqueValueEntity.create();
        entity.setRealmId(domain.getRealmId()); entity.setSchemaId(domain.getSchemaId()); entity.setIdentityId(domain.getIdentityId()); entity.setAttributeDefinitionId(domain.getAttributeDefinitionId()); entity.setNormalizedValue(domain.getNormalizedValue().value()); return entity;
    }
    public IdentityProfileUniqueValue toDomain(IdentityProfileUniqueValueEntity entity) {
        return IdentityProfileUniqueValue.reconstitute(entity.getUniqueValueId(), entity.getRealmId(), entity.getSchemaId(), entity.getIdentityId(), entity.getAttributeDefinitionId(), entity.getNormalizedValue(), entity.getCreatedAt());
    }
}
