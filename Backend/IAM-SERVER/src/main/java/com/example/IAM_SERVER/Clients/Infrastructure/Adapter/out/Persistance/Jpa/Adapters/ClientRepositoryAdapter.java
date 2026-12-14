
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientRepositoryPort;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.Client;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements ClientRepositoryPort {

    private final ClientJpaRepository jpaRepository;
    private final ClientMapper mapper;

    // Insert or update Client using JPA

    @Override
    @Transactional
    public Client save(Client client) {

        ClientEntity savedEntity =
                jpaRepository.saveAndFlush(
                        mapper.toEntity(client)
                );

        return mapper.toDomain(savedEntity);
    }

    // Find Client by database ID using native SQL
    @Override
    @Transactional(readOnly = true)
    public Optional<Client> findById(UUID id) {

        return jpaRepository.findClientById(id)
                .map(mapper::toDomain);
    }

    // Find Client using Realm ID and Client ID using native SQL
    @Override
    @Transactional(readOnly = true)
    public Optional<Client> findByRealmIdAndClientId(
            UUID realmId,
            String clientId
    ) {

        return jpaRepository
                .findClientByRealmIdAndClientId(realmId, clientId)
                .map(mapper::toDomain);
    }

    // Check Client existence using native SQL
    @Override
    @Transactional(readOnly = true)
    public boolean existsByRealmIdAndClientId(
            UUID realmId,
            String clientId
    ) {

        return jpaRepository.existsClientByRealmIdAndClientId(
                realmId,
                clientId
        );
    }

    // Delete Client using JPA
    @Override
    @Transactional
    public void deleteById(UUID id) {

        jpaRepository.deleteById(id);
    }
}
