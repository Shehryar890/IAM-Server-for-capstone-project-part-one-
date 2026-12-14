
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.SecretTokenAuthMethodEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface SecretTokenAuthMethodJpaRepository
        extends JpaRepository<SecretTokenAuthMethodEntity, UUID> {

    @Query(value = """
            SELECT *
            FROM secrettokenauthmethod
            WHERE client_authentication_id = :clientAuthenticationId
            """, nativeQuery = true)
    Optional<SecretTokenAuthMethodEntity> findByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM secrettokenauthmethod
                WHERE client_authentication_id = :clientAuthenticationId
            )
            """, nativeQuery = true)
    boolean existsByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );

    @Modifying
    @Query(value = """
            DELETE FROM secrettokenauthmethod
            WHERE client_authentication_id = :clientAuthenticationId
            """, nativeQuery = true)
    int deleteByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );
}
