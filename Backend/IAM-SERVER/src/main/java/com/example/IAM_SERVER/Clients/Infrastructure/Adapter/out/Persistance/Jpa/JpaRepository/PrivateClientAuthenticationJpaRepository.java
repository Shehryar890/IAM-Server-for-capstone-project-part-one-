
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PrivateClientAuthenticationJpaRepository
        extends JpaRepository<PrivateClientAuthenticationEntity, UUID> {

    @Query(
            value = """
            SELECT *
            FROM privateclient_authentication
            WHERE client_id = :clientId
            """,
            nativeQuery = true
    )
    Optional<PrivateClientAuthenticationEntity> findByClientId(
            @Param("clientId") UUID clientId
    );

    @Query(
            value = """
            SELECT EXISTS (
                SELECT 1
                FROM privateclient_authentication
                WHERE client_id = :clientId
            )
            """,
            nativeQuery = true
    )
    boolean existsByClientId(
            @Param("clientId") UUID clientId
    );

    @Modifying
    @Query(
            value = """
            DELETE FROM privateclient_authentication
            WHERE client_id = :clientId
            """,
            nativeQuery = true
    )
    void deleteByClientId(
            @Param("clientId") UUID clientId
    );
}
