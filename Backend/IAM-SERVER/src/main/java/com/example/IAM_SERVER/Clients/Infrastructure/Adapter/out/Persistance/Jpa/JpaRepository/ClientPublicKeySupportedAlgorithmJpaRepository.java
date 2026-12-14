
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface ClientPublicKeySupportedAlgorithmJpaRepository
        extends JpaRepository<ClientPublicKeySupportedAlgorithmEntity, UUID> {

    @Query(value = """
            SELECT *
            FROM client_public_key_supported_algorithms
            WHERE code = :code
            """, nativeQuery = true)
    Optional<ClientPublicKeySupportedAlgorithmEntity> findByCode(
            @Param("code") String code
    );

    @Query(value = """
            SELECT *
            FROM client_public_key_supported_algorithms
            ORDER BY code
            """, nativeQuery = true)
    List<ClientPublicKeySupportedAlgorithmEntity> findAllSupportedAlgorithms();
}
