package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileDataType;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileDataTypeEntity;
import org.springframework.stereotype.Component;

@Component
public class IdentityProfileDataTypeMapper {
    public IdentityProfileDataTypeEntity toEntity(IdentityProfileDataType domain) {
        IdentityProfileDataTypeEntity entity = IdentityProfileDataTypeEntity.create();
        entity.setDataTypeKey(domain.getDataTypeKey().name()); entity.setName(domain.getName()); entity.setDescription(domain.getDescription()); entity.setEnabled(domain.isEnabled()); return entity;
    }
    public IdentityProfileDataType toDomain(IdentityProfileDataTypeEntity entity) {
        return IdentityProfileDataType.reconstitute(entity.getDataTypeId(), entity.getDataTypeKey(), entity.getName(), entity.getDescription(), entity.isEnabled(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
