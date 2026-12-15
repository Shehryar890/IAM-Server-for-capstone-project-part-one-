
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientScope;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientScopeRepositoryPort;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientScopeEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientScopeJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientScopeMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ClientScopeRepositoryAdapter
        implements ClientScopeRepositoryPort {

    private final ClientScopeJpaRepository jpaRepository;
    private final ClientScopeMapper mapper;

    @PersistenceContext
    private EntityManager entityManager;

//    @Override
//    @Transactional
//    public ClientScope save(ClientScope clientScope) {
////
////        ClientEntity client = entityManager.getReference(
////                ClientEntity.class,
////                clientScope.getClientId()
////        );
////
////        OauthScopeEntity scope = entityManager.getReference(
////                OauthScopeEntity.class,
////                clientScope.getScopeId()
////        );
////
////        ClientScopeEntity entity = mapper.toEntity(
////                clientScope,
////                client,
////                scope
////        );
////
////        ClientScopeEntity savedEntity =
////                jpaRepository.saveAndFlush(entity);
////
////        return mapper.toDomain(savedEntity);
//    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientScope> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientScope> findByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    ) {
        return jpaRepository.findByClientIdAndScopeId(
                        clientId,
                        scopeId
                )
                .map(mapper::toDomain);
    }

    @Override
    @Transactional
    public List<ClientScope> saveAll(List<ClientScope> clientScopes) {

        if (clientScopes == null || clientScopes.isEmpty()) {
            return List.of();
        }

        // All ClientScope objects must belong to the same Client.
        UUID clientId = clientScopes.getFirst().getClientId();

        boolean containsDifferentClient = clientScopes.stream()
                .anyMatch(clientScope ->
                        !clientId.equals(clientScope.getClientId())
                );

        if (containsDifferentClient) {
            throw new IllegalArgumentException(
                    "All client scopes must belong to the same client."
            );
        }

        // Get one Client reference for all ClientScope records.
        ClientEntity client = entityManager.getReference(
                ClientEntity.class,
                clientId
        );

        // Convert domain objects into JPA entities.
        List<ClientScopeEntity> entities = clientScopes.stream()
                .map(clientScope -> {

                    OauthScopeEntity scope = entityManager.getReference(
                            OauthScopeEntity.class,
                            clientScope.getScopeId()
                    );

                    return mapper.toEntity(
                            clientScope,
                            client,
                            scope
                    );
                })
                .toList();

        // Save all records.
        List<ClientScopeEntity> savedEntities =
                jpaRepository.saveAllAndFlush(entities);

        // Convert persisted entities back into domain objects.
        return savedEntities.stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientScope> findAllByClientId(UUID clientId) {
        return jpaRepository.findAllByClientId(clientId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientScope> findAllByScopeId(UUID scopeId) {
        return jpaRepository.findAllByScopeId(scopeId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    ) {
        return jpaRepository.existsByClientIdAndScopeId(
                clientId,
                scopeId
        );
    }

    @Override
    @Transactional
    public void deleteByClientIdAndScopeId(
            UUID clientId,
            UUID scopeId
    ) {
        jpaRepository.deleteByClientIdAndScopeId(
                clientId,
                scopeId
        );
    }

    @Override
    @Transactional
    public void deleteAllByClientId(UUID clientId) {
        jpaRepository.deleteAllByClientId(clientId);
    }
}
