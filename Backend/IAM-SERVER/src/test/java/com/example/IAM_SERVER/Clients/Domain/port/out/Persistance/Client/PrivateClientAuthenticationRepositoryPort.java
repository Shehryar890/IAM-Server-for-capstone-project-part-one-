
package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.PrivateClientAuthentication;

import java.util.Optional;
import java.util.UUID;

public interface PrivateClientAuthenticationRepositoryPort {

    PrivateClientAuthentication save(
            PrivateClientAuthentication authentication
    );

    Optional<PrivateClientAuthentication> findById(UUID id);

    Optional<PrivateClientAuthentication> findByClientId(UUID clientId);

    boolean existsByClientId(UUID clientId);

    void deleteByClientId(UUID clientId);
}
