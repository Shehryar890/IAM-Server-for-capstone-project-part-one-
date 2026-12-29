package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository;

import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileAttributeDefinitionEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IdentityProfileAttributeDefinitionJpaRepository
        extends JpaRepository<IdentityProfileAttributeDefinitionEntity, UUID> {

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM identity_profile_attribute_definition
                WHERE schema_id = :schemaId
                  AND LOWER(name) = LOWER(:name)
            )
            """, nativeQuery = true)
    boolean existsBySchemaIdAndName(
            @Param("schemaId") UUID schemaId,
            @Param("name") String name
    );

    @Query("""
            SELECT attribute
            FROM IdentityProfileAttributeDefinitionEntity attribute
            WHERE attribute.schema.schemaId = :schemaId
            ORDER BY attribute.createdAt ASC
            """)
    List<IdentityProfileAttributeDefinitionEntity> findAllBySchemaId(
            @Param("schemaId") UUID schemaId
    );

    @Query("""
            SELECT attribute
            FROM IdentityProfileAttributeDefinitionEntity attribute
            WHERE attribute.attributeDefinitionId = :attributeId
              AND attribute.schema.schemaId = :schemaId
            """)
    Optional<IdentityProfileAttributeDefinitionEntity> findByIdAndSchemaId(
            @Param("attributeId") UUID attributeId,
            @Param("schemaId") UUID schemaId
    );

    @Modifying(clearAutomatically = true)
    @Query("""
            DELETE FROM IdentityProfileAttributeDefinitionEntity attribute
            WHERE attribute.attributeDefinitionId = :attributeId
              AND attribute.schema.schemaId = :schemaId
            """)
    int deleteByIdAndSchemaId(
            @Param("attributeId") UUID attributeId,
            @Param("schemaId") UUID schemaId
    );
}