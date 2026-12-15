
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientPublicKeyAuthenticationRepositoryPort;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeyAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientPublicKeyAuthenticationJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientPublicKeyAuthenticationMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ClientPublicKeyAuthenticationRepositoryAdapter
        implements ClientPublicKeyAuthenticationRepositoryPort {

    private final ClientPublicKeyAuthenticationJpaRepository jpaRepository;
    private final ClientPublicKeyAuthenticationMapper mapper;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public ClientPublicKeyAuthentication save(
            ClientPublicKeyAuthentication authentication
    ) {

        PrivateClientAuthenticationEntity clientAuthentication =
                entityManager.getReference(
                        PrivateClientAuthenticationEntity.class,
                        authentication.getClientAuthenticationId()
                );

        ClientPublicKeySupportedAlgorithmEntity supportedAlgorithm =
                entityManager.getReference(
                        ClientPublicKeySupportedAlgorithmEntity.class,
                        authentication.getSupportedAlgorithmId()
                );

        ClientPublicKeyAuthenticationEntity entity =
                mapper.toEntity(
                        authentication,
                        clientAuthentication,
                        supportedAlgorithm
                );

        ClientPublicKeyAuthenticationEntity savedEntity =
                jpaRepository.saveAndFlush(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientPublicKeyAuthentication> findByClientAuthenticationId(
            UUID clientAuthenticationId
    ) {
        return jpaRepository.findByClientAuthenticationId(clientAuthenticationId)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientPublicKeyAuthentication> findByKeyId(String keyId) {
        return jpaRepository.findByKeyId(keyId)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByClientAuthenticationId(
            UUID clientAuthenticationId
    ) {
        return jpaRepository.existsByClientAuthenticationId(
                clientAuthenticationId
        );
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByKeyId(String keyId) {
        return jpaRepository.existsByKeyId(keyId);
    }

    @Override
    @Transactional
    public void deleteByClientAuthenticationId(
            UUID clientAuthenticationId
    ) {
        jpaRepository.deleteByClientAuthenticationId(clientAuthenticationId);
    }
}
