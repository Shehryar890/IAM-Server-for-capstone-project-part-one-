package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.PrivateClientAuthentication;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.PrivateClientAuthenticationRepositoryPort;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationMethodEntity;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.PrivateClientAuthenticationJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.PrivateClientAuthenticationMethodJpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.PrivateClientAuthenticationMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class PrivateClientAuthenticationRepositoryAdapter
        implements PrivateClientAuthenticationRepositoryPort {

    private final PrivateClientAuthenticationJpaRepository jpaRepository;

    private final ClientJpaRepository clientJpaRepository;

    private final PrivateClientAuthenticationMethodJpaRepository authenticationMethodJpaRepository;

    private final PrivateClientAuthenticationMapper mapper;

    @Override
    @Transactional
    public PrivateClientAuthentication save(
            PrivateClientAuthentication authentication
    ) {

        // Obtain a reference to the existing Client.
        ClientEntity clientReference =
                clientJpaRepository.getReferenceById(
                        authentication.getClientId()
                );

        // Obtain a reference to the existing authentication method.
        PrivateClientAuthenticationMethodEntity authenticationMethodReference =
                authenticationMethodJpaRepository.getReferenceById(
                        authentication.getAuthenticationMethodId()
                );

        // Convert domain object into JPA entity.
        PrivateClientAuthenticationEntity entity =
                mapper.toEntity(
                        authentication,
                        clientReference,
                        authenticationMethodReference
                );

        // Persist the entity.
        PrivateClientAuthenticationEntity savedEntity =
                jpaRepository.saveAndFlush(entity);

        // Return the persisted domain object.
        return mapper.toDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PrivateClientAuthentication> findById(UUID id) {

        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PrivateClientAuthentication> findByClientId(
            UUID clientId
    ) {

        return jpaRepository.findByClientId(clientId)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByClientId(UUID clientId) {

        return jpaRepository.existsByClientId(clientId);
    }

    @Override
    @Transactional
    public void deleteByClientId(UUID clientId) {

        jpaRepository.deleteByClientId(clientId);
    }
}