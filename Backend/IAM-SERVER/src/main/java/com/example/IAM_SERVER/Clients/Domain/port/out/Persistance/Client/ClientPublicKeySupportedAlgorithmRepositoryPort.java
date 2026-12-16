
package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientPublicKeySupportedAlgorithmRepositoryPort {

    Optional<ClientPublicKeySupportedAlgorithm> findById(
            UUID id
    );

    Optional<ClientPublicKeySupportedAlgorithm> findByCode(
            String code
    );

    List<ClientPublicKeySupportedAlgorithm> findAll();
}
