package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.RepositoryAdapter;

import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.RealmProfileSchemaEntity;
import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository.RealmProfileSchemaJpaRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class JpaRealmProfileSchemaRepository
        implements RealmProfileSchemaRepositoryPort {

    private final RealmProfileSchemaJpaRepository jpaRepository;


    @Override
    @Transactional
    public UUID save(UUID realmId) {

        RealmProfileSchemaEntity entity =
                RealmProfileSchemaEntity.create();

        entity.setRealmId(realmId);
        entity.setVersion(1);

        RealmProfileSchemaEntity savedEntity =
                jpaRepository.saveAndFlush(entity);

        return savedEntity.getSchemaId();
    }


    @Override
    public Optional<UUID> findSchemaIdByRealmId(UUID realmId) {

        return jpaRepository.findSchemaIdByRealmId(realmId);
    }


    @Override
    public boolean existsByRealmId(UUID realmId) {

        return jpaRepository.existsByRealmId(realmId);
    }
}