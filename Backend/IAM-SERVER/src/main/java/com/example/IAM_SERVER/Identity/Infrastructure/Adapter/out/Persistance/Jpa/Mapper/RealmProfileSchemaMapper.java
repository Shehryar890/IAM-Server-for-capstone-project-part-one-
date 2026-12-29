package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.RealmProfileSchema;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.RealmProfileSchemaEntity;
import org.springframework.stereotype.Component;

@Component
public class RealmProfileSchemaMapper {
    public RealmProfileSchemaEntity toEntity(RealmProfileSchema domain) {
        RealmProfileSchemaEntity entity = RealmProfileSchemaEntity.create();
        entity.setRealmId(domain.getRealmId()); entity.setVersion(domain.getVersion()); return entity;
    }
    public RealmProfileSchema toDomain(RealmProfileSchemaEntity entity) {
        return RealmProfileSchema.reconstitute(entity.getSchemaId(), entity.getRealmId(), entity.getVersion(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
