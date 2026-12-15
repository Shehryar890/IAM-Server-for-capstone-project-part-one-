
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientRedirectUriRepositoryPort;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientRedirectUriEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientRedirectUriJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientRedirectUriMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ClientRedirectUriRepositoryAdapter
        implements ClientRedirectUriRepositoryPort {

    private final ClientRedirectUriJpaRepository redirectUriJpaRepository;
    private final ClientJpaRepository clientJpaRepository;
    private final ClientRedirectUriMapper mapper;

    @Override
    @Transactional
    public List<ClientRedirectUri> saveAll(
            List<ClientRedirectUri> clientRedirectUris
    ) {

        if (clientRedirectUris == null || clientRedirectUris.isEmpty()) {
            return List.of();
        }

        // All redirect URIs in this batch must belong to the same Client.
        UUID clientId = clientRedirectUris.getFirst().getClientId();

        // Validate the batch before persisting.
        boolean containsDifferentClient = clientRedirectUris.stream()
                .anyMatch(uri -> !clientId.equals(uri.getClientId()));

        if (containsDifferentClient) {
            throw new IllegalArgumentException(
                    "All redirect URIs must belong to the same client."
            );
        }

        // Obtain one lazy reference. Normally, this does not execute a SELECT.
        ClientEntity clientReference =
                clientJpaRepository.getReferenceById(clientId);

        // Convert domain objects into persistence entities.
        List<ClientRedirectUriEntity> entities =
                clientRedirectUris.stream()
                        .map(uri -> mapper.toEntity(uri, clientReference))
                        .toList();

        // Persist the complete batch.
        List<ClientRedirectUriEntity> savedEntities =
                redirectUriJpaRepository.saveAllAndFlush(entities);

        // Return domain objects containing database-generated values.
        return savedEntities.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientRedirectUri> findById(UUID id) {

        return redirectUriJpaRepository.findRedirectUriById(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientRedirectUri> findByClientId(UUID clientId) {

        return redirectUriJpaRepository
                .findAllRedirectUrisByClientId(clientId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByClientIdAndRedirectUri(
            UUID clientId,
            RedirectUri redirectUri
    ) {

        return redirectUriJpaRepository.existsRedirectUriForClient(
                clientId,
                redirectUri.value()
        );
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {

        redirectUriJpaRepository.deleteRedirectUriById(id);
    }

    @Override
    @Transactional
    public void deleteAllByClientId(UUID clientId) {

        redirectUriJpaRepository.deleteAllRedirectUrisByClientId(clientId);
    }
}
