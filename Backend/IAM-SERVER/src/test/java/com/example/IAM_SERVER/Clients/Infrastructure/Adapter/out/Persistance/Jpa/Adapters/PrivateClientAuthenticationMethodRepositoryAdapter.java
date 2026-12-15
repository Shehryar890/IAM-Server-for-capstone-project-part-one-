package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.AuthMethodType;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.PrivateClientAuthenticationMethodRepositoryPort;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.PrivateClientAuthenticationMethodJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.PrivateClientAuthenticationMethodMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class PrivateClientAuthenticationMethodRepositoryAdapter
        implements PrivateClientAuthenticationMethodRepositoryPort {

    private final PrivateClientAuthenticationMethodJpaRepository jpaRepository;
    private final PrivateClientAuthenticationMethodMapper mapper;


    @Override
    @Transactional(readOnly = true)
    public Optional<AuthMethodType> findTypeById(UUID id) {

        return jpaRepository.findById(id)
                .map(entity -> AuthMethodType.fromCode(entity.getCode()));
    }
}