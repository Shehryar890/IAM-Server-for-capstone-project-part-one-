
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.SecretTokenAuthMethodRepositoryPort;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.SecretTokenAuthMethodEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.SecretTokenAuthMethodJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.SecretTokenAuthMethodMapper;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class SecretTokenAuthMethodRepositoryAdapter
        implements SecretTokenAuthMethodRepositoryPort {

    private final SecretTokenAuthMethodJpaRepository jpaRepository;
    private final SecretTokenAuthMethodMapper mapper;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public SecretTokenAuthMethod save(
            SecretTokenAuthMethod secretTokenAuthMethod
    ) {
        PrivateClientAuthenticationEntity clientAuthentication =
                entityManager.getReference(
                        PrivateClientAuthenticationEntity.class,
                        secretTokenAuthMethod.getClientAuthenticationId()
                );

        SecretTokenAuthMethodEntity entity =
                mapper.toEntity(
                        secretTokenAuthMethod,
                        clientAuthentication
                );

        SecretTokenAuthMethodEntity savedEntity =
                jpaRepository.saveAndFlush(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SecretTokenAuthMethod> findByClientAuthenticationId(
            UUID clientAuthenticationId
    ) {
        return jpaRepository.findByClientAuthenticationId(
                        clientAuthenticationId
                )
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
    @Transactional
    public void deleteByClientAuthenticationId(
            UUID clientAuthenticationId
    ) {
        jpaRepository.deleteByClientAuthenticationId(
                clientAuthenticationId
        );
    }
}
