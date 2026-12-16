
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Adapters;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientPublicKeySupportedAlgorithmRepositoryPort;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository.ClientPublicKeySupportedAlgorithmJpaRepository;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper.ClientPublicKeySupportedAlgorithmMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientPublicKeySupportedAlgorithmRepositoryAdapter
        implements ClientPublicKeySupportedAlgorithmRepositoryPort {

    private final ClientPublicKeySupportedAlgorithmJpaRepository jpaRepository;

    private final ClientPublicKeySupportedAlgorithmMapper mapper;

    @Override
    public Optional<ClientPublicKeySupportedAlgorithm> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<ClientPublicKeySupportedAlgorithm> findByCode(String code) {
        return jpaRepository.findByCode(code)
                .map(mapper::toDomain);
    }

    @Override
    public List<ClientPublicKeySupportedAlgorithm> findAll() {
        return jpaRepository.findAllSupportedAlgorithms()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
