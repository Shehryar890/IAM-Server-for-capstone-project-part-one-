package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository;

import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.RealmProfileSchemaEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RealmProfileSchemaJpaRepository
        extends JpaRepository<RealmProfileSchemaEntity, UUID> {

    /*
     * FIND SCHEMA ID BY REALM ID
     *
     * We only need the schema UUID for attribute creation.
     * There is no reason to load the complete entity.
     */
    @Query(value = """
            SELECT schema_id
            FROM realm_profile_schema
            WHERE realm_id = :realmId
            """, nativeQuery = true)
    Optional<UUID> findSchemaIdByRealmId(
            @Param("realmId") UUID realmId
    );


    /*
     * CHECK WHETHER A PROFILE SCHEMA EXISTS FOR A REALM
     */
    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM realm_profile_schema
                WHERE realm_id = :realmId
            )
            """, nativeQuery = true)
    boolean existsByRealmId(
            @Param("realmId") UUID realmId
    );
}
