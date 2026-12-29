package com.example.IAM_SERVER.Identity.Domain.Ports.out;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IdentityProfileAttributeDefinitionRepositoryPort {

    IdentityProfileAttributeDefinition save(
            IdentityProfileAttributeDefinition attributeDefinition
    );

    boolean existsBySchemaIdAndName(
            UUID schemaId,
            String name
    );

    List<IdentityProfileAttributeDefinition> findAllBySchemaId(
            UUID schemaId
    );

    Optional<IdentityProfileAttributeDefinition> findByIdAndSchemaId(
            UUID attributeId,
            UUID schemaId
    );

    boolean deleteByIdAndSchemaId(
            UUID attributeId,
            UUID schemaId
    );
    IdentityProfileAttributeDefinition update(
            IdentityProfileAttributeDefinition attributeDefinition
    );
}