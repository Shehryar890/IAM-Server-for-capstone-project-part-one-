package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.Identity;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityEntity;
import org.springframework.stereotype.Component;

@Component
public class IdentityMapper {
    public IdentityEntity toEntity(Identity domain) {
        IdentityEntity entity = IdentityEntity.create();
        entity.setRealmId(domain.getRealmId());
        entity.setUsername(domain.getUsername().value());
        entity.setEmail(domain.getEmail() == null ? null : domain.getEmail().value());
        entity.setEnabled(domain.isEnabled());
        return entity;
    }
    public Identity toDomain(IdentityEntity entity) {
        return Identity.reconstitute(entity.getIdentityId(), entity.getRealmId(), entity.getUsername(), entity.getEmail(), entity.isEnabled(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
