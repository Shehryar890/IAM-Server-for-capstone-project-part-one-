
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientScopeEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientScopeJpaRepository
        extends JpaRepository<ClientScopeEntity, UUID> {

    @Query(value = """
            SELECT *
            FROM client_scope
            WHERE client_id = :clientId
            AND scope_id = :scopeId
            """, nativeQuery = true)
    Optional<ClientScopeEntity> findByClientIdAndScopeId(
            @Param("clientId") UUID clientId,
            @Param("scopeId") UUID scopeId
    );

    @Query(value = """
            SELECT *
            FROM client_scope
            WHERE client_id = :clientId
            ORDER BY created_at
            """, nativeQuery = true)
    List<ClientScopeEntity> findAllByClientId(
            @Param("clientId") UUID clientId
    );

    @Query(value = """
            SELECT *
            FROM client_scope
            WHERE scope_id = :scopeId
            ORDER BY created_at
            """, nativeQuery = true)
    List<ClientScopeEntity> findAllByScopeId(
            @Param("scopeId") UUID scopeId
    );

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM client_scope
                WHERE client_id = :clientId
                AND scope_id = :scopeId
            )
            """, nativeQuery = true)
    boolean existsByClientIdAndScopeId(
            @Param("clientId") UUID clientId,
            @Param("scopeId") UUID scopeId
    );

    @Modifying
    @Query(value = """
            DELETE FROM client_scope
            WHERE client_id = :clientId
            AND scope_id = :scopeId
            """, nativeQuery = true)
    int deleteByClientIdAndScopeId(
            @Param("clientId") UUID clientId,
            @Param("scopeId") UUID scopeId
    );

    @Modifying
    @Query(value = """
            DELETE FROM client_scope
            WHERE client_id = :clientId
            """, nativeQuery = true)
    int deleteAllByClientId(
            @Param("clientId") UUID clientId
    );
}
