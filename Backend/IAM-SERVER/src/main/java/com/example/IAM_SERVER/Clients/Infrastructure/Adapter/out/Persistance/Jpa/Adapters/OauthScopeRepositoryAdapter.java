
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;



import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.OauthScopeRepositoryPort;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.OauthScopeJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.OauthScopeMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OauthScopeRepositoryAdapter implements OauthScopeRepositoryPort {

    private final OauthScopeJpaRepository jpaRepository;

    private final OauthScopeMapper mapper;

    @Override
    public Optional<OauthScope> findById(UUID id) {

        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OauthScope> findAllByIds(List<UUID> scopeIds) {

        return jpaRepository.findAllById(scopeIds)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
