package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.Client;

import java.util.Optional;
import java.util.UUID;

public interface ClientRepositoryPort {

    Client save(Client client);

    Optional<Client> findById(UUID id);

    Optional<Client> findByRealmIdAndClientId(
            UUID realmId,
            String clientId
    );

    boolean existsByRealmIdAndClientId(
            UUID realmId,
            String clientId
    );

    void deleteById(UUID id);
}