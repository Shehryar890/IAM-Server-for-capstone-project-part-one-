package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;


import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientRedirectUriEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRedirectUriJpaRepository
        extends JpaRepository<ClientRedirectUriEntity, UUID> {

    // Find redirect URI by its database ID
    @Query(value = """
            SELECT *
            FROM client_redirect_uri
            WHERE id = :id
            """, nativeQuery = true)
    Optional<ClientRedirectUriEntity> findRedirectUriById(
            @Param("id") UUID id
    );


    // Find all redirect URIs registered for a Client
    @Query(value = """
            SELECT *
            FROM client_redirect_uri
            WHERE client_id = :clientId
            ORDER BY created_at ASC, id ASC
            """, nativeQuery = true)
    List<ClientRedirectUriEntity> findAllRedirectUrisByClientId(
            @Param("clientId") UUID clientId
    );


    // Check whether a redirect URI is already registered for a Client
    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM client_redirect_uri
                WHERE client_id = :clientId
                  AND redirect_uri = :redirectUri
            )
            """, nativeQuery = true)
    boolean existsRedirectUriForClient(
            @Param("clientId") UUID clientId,
            @Param("redirectUri") String redirectUri
    );


    // Delete a redirect URI using its database ID
    @Modifying
    @Query(value = """
            DELETE FROM client_redirect_uri
            WHERE id = :id
            """, nativeQuery = true)
    int deleteRedirectUriById(
            @Param("id") UUID id
    );


    // Delete all redirect URIs registered for a Client
    @Modifying
    @Query(value = """
            DELETE FROM client_redirect_uri
            WHERE client_id = :clientId
            """, nativeQuery = true)
    int deleteAllRedirectUrisByClientId(
            @Param("clientId") UUID clientId
    );
}
