package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.RepositoryAdapter;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileAttributeDefinitionRepositoryPort;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileAttributeDefinitionEntity;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileDataTypeEntity;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.RealmProfileSchemaEntity;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.IdentityProfileAttributeDefinitionMapper;

import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository.IdentityProfileAttributeDefinitionJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaIdentityProfileAttributeDefinitionRepository
        implements IdentityProfileAttributeDefinitionRepositoryPort {

    private final IdentityProfileAttributeDefinitionJpaRepository jpaRepository;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public IdentityProfileAttributeDefinition save(
            IdentityProfileAttributeDefinition attributeDefinition
    ) {
        IdentityProfileAttributeDefinitionEntity entity =
                IdentityProfileAttributeDefinitionMapper.toEntity(attributeDefinition);

        entity.setSchema(
                entityManager.getReference(
                        RealmProfileSchemaEntity.class,
                        attributeDefinition.getSchemaId()
                )
        );

        entity.setDataType(
                entityManager.getReference(
                        IdentityProfileDataTypeEntity.class,
                        attributeDefinition.getDataTypeId()
                )
        );

        IdentityProfileAttributeDefinitionEntity savedEntity =
                jpaRepository.saveAndFlush(entity);

        return IdentityProfileAttributeDefinitionMapper.toDomain(savedEntity);
    }

    @Override
    public boolean existsBySchemaIdAndName(UUID schemaId, String name) {
        return jpaRepository.existsBySchemaIdAndName(schemaId, name);
    }

    @Override
    public List<IdentityProfileAttributeDefinition> findAllBySchemaId(UUID schemaId) {
        return jpaRepository.findAllBySchemaId(schemaId)
                .stream()
                .map(IdentityProfileAttributeDefinitionMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<IdentityProfileAttributeDefinition> findByIdAndSchemaId(
            UUID attributeId,
            UUID schemaId
    ) {
        return jpaRepository.findByIdAndSchemaId(attributeId, schemaId)
                .map(IdentityProfileAttributeDefinitionMapper::toDomain);
    }

    @Override
    @Transactional
    public boolean deleteByIdAndSchemaId(UUID attributeId, UUID schemaId) {
        return jpaRepository.deleteByIdAndSchemaId(attributeId, schemaId) > 0;
    }
    @Override
    @Transactional
    public IdentityProfileAttributeDefinition update(
            IdentityProfileAttributeDefinition attributeDefinition
    ) {

        IdentityProfileAttributeDefinitionEntity entity =
                jpaRepository.findByIdAndSchemaId(
                        attributeDefinition.getAttributeDefinitionId(),
                        attributeDefinition.getSchemaId()
                ).orElseThrow(() ->
                        new IllegalStateException("Profile attribute definition not found")
                );

        entity.setName(attributeDefinition.getName().value());
        entity.setRequired(attributeDefinition.isRequired());
        entity.setUniqueValue(attributeDefinition.isUniqueValue());
        entity.setEditableBy(attributeDefinition.getEditableBy().name());

        jpaRepository.flush();

        return IdentityProfileAttributeDefinitionMapper.toDomain(entity);
    }
}