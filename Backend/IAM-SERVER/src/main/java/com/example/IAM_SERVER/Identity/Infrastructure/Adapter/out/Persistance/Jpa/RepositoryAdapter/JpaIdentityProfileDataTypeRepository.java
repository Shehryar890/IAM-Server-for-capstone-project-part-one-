package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.RepositoryAdapter;

import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileDataTypeRepositoryPort;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository.IdentityProfileDataTypeJpaRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaIdentityProfileDataTypeRepository
        implements IdentityProfileDataTypeRepositoryPort {

    private final IdentityProfileDataTypeJpaRepository jpaRepository;


    @Override
    public boolean existsById(UUID dataTypeId) {

        return jpaRepository.existsById(dataTypeId);
    }
}
