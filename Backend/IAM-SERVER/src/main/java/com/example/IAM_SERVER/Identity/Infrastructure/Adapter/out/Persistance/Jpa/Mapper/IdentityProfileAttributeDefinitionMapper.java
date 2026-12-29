
package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileAttributeDefinitionEntity;

public final class IdentityProfileAttributeDefinitionMapper {

    private IdentityProfileAttributeDefinitionMapper() {
    }

    /*
     * DOMAIN -> JPA ENTITY
     */
    public static IdentityProfileAttributeDefinitionEntity toEntity(
            IdentityProfileAttributeDefinition domain
    ) {

        IdentityProfileAttributeDefinitionEntity entity =
                IdentityProfileAttributeDefinitionEntity.create();

        entity.setName(domain.getName().value());
        entity.setRequired(domain.isRequired());
        entity.setUniqueValue(domain.isUniqueValue());
        entity.setEditableBy(domain.getEditableBy().name());

        return entity;
    }


    /*
     * JPA ENTITY -> DOMAIN
     */
    public static IdentityProfileAttributeDefinition toDomain(
            IdentityProfileAttributeDefinitionEntity entity
    ) {

        return IdentityProfileAttributeDefinition.reconstitute(
                entity.getAttributeDefinitionId(),
                entity.getSchema().getSchemaId(),
                entity.getDataType().getDataTypeId(),
                entity.getName(),
                entity.isRequired(),
                entity.isUniqueValue(),
                EditableBy.valueOf(entity.getEditableBy()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
