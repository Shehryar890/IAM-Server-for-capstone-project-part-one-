package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ClientJpaRepository
        extends JpaRepository<ClientEntity, UUID> {

    // Find Client by its database ID
    @Query(value = """
            SELECT
                c.id,
                c.realm_id,
                c.client_id,
                c.name,
                c.client_type,
                c.created_at,
                c.updated_at
            FROM client c
            WHERE c.id = :id
            """, nativeQuery = true)
    Optional<ClientEntity> findClientById(
            @Param("id") UUID id
    );


    // Find Client using Realm ID and Client ID
    @Query(value = """
            SELECT
                c.id,
                c.realm_id,
                c.client_id,
                c.name,
                c.client_type,
                c.created_at,
                c.updated_at
            FROM client c
            WHERE c.realm_id = :realmId
              AND c.client_id = :clientId
            """, nativeQuery = true)
    Optional<ClientEntity> findClientByRealmIdAndClientId(
            @Param("realmId") UUID realmId,
            @Param("clientId") String clientId
    );


    // Check whether a Client already exists
    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM client c
                WHERE c.realm_id = :realmId
                  AND c.client_id = :clientId
            )
            """, nativeQuery = true)
    boolean existsClientByRealmIdAndClientId(
            @Param("realmId") UUID realmId,
            @Param("clientId") String clientId
    );

}