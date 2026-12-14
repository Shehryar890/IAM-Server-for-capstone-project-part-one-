
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeyAuthenticationEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ClientPublicKeyAuthenticationJpaRepository
        extends JpaRepository<ClientPublicKeyAuthenticationEntity, UUID> {

    @Query(value = """
            SELECT *
            FROM clientpublickey_authentication
            WHERE client_authentication_id = :clientAuthenticationId
            """, nativeQuery = true)
    Optional<ClientPublicKeyAuthenticationEntity> findByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );

    @Query(value = """
            SELECT *
            FROM clientpublickey_authentication
            WHERE key_id = :keyId
            """, nativeQuery = true)
    Optional<ClientPublicKeyAuthenticationEntity> findByKeyId(
            @Param("keyId") String keyId
    );

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM clientpublickey_authentication
                WHERE client_authentication_id = :clientAuthenticationId
            )
            """, nativeQuery = true)
    boolean existsByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM clientpublickey_authentication
                WHERE key_id = :keyId
            )
            """, nativeQuery = true)
    boolean existsByKeyId(
            @Param("keyId") String keyId
    );

    @Modifying
    @Query(value = """
            DELETE FROM clientpublickey_authentication
            WHERE client_authentication_id = :clientAuthenticationId
            """, nativeQuery = true)
    int deleteByClientAuthenticationId(
            @Param("clientAuthenticationId") UUID clientAuthenticationId
    );
}
