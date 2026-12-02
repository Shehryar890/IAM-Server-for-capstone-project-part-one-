package com.example.IAM_SERVER.Realm.Adapter.out.Jpa.RepositoryAdapter;

import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.Entities.RealmEntity;
import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.SpringDataRepo.RealmJpaRepository;
import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.mapper.RealmMapper;
import com.example.IAM_SERVER.Realm.Domain.Model.Realm;

import com.example.IAM_SERVER.Realm.Domain.Port.Database.RealmDatabasePort;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RealmJpaAdapter implements RealmDatabasePort {

    private final RealmJpaRepository realmJpaRepository;

    @Override
    @Transactional
    public Realm save(Realm realm) {

        // 1. Convert domain object into JPA entity
        RealmEntity realmEntity = RealmMapper.toEntity(realm);

        // 2. Persist entity using Hibernate
        RealmEntity savedEntity = realmJpaRepository.save(realmEntity);

        // 3. Convert persisted entity back into domain object
        return RealmMapper.toDomain(savedEntity);
    }
    @Override
    @Transactional(readOnly = true)
    public boolean existsByRealmKey(com.example.IAM_SERVER.Realm.Domain.ValueObjects.RealmKey realmKey) {

        return realmJpaRepository.existsByRealmKey(realmKey.value());
    }
}