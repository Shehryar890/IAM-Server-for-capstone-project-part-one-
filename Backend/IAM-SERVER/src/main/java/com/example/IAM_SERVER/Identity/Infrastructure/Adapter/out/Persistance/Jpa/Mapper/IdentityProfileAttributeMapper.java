package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttribute;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.*;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdentityProfileAttributeMapper {
    private final EntityManager entityManager;
    public IdentityProfileAttributeEntity toEntity(IdentityProfileAttribute domain) {
        IdentityProfileAttributeEntity entity = IdentityProfileAttributeEntity.create();
        entity.setIdentity(entityManager.getReference(IdentityEntity.class, domain.getIdentityId()));
        entity.setAttributeDefinition(entityManager.getReference(IdentityProfileAttributeDefinitionEntity.class, domain.getAttributeDefinitionId()));
        entity.setAttributeValue(domain.getAttributeValue().value()); return entity;
    }
    public IdentityProfileAttribute toDomain(IdentityProfileAttributeEntity entity) {
        return IdentityProfileAttribute.reconstitute(entity.getAttributeId(), entity.getIdentity().getIdentityId(), entity.getAttributeDefinition().getAttributeDefinitionId(), entity.getAttributeValue(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
