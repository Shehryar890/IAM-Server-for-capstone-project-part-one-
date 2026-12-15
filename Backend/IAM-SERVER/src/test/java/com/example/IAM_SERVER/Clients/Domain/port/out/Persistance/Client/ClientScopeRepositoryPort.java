
package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientScope;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientScopeRepositoryPort {

    List<ClientScope> saveAll(List<ClientScope> clientScopes);

    Optional<ClientScope> findById(UUID id);

    Optional<ClientScope> findByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    );

    List<ClientScope> findAllByClientId(UUID clientId);

    List<ClientScope> findAllByScopeId(UUID scopeId);

    boolean existsByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    );

    void deleteByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    );

    void deleteAllByClientId(UUID clientId);
}
