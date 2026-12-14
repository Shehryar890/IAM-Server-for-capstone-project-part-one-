package com.example.IAM_SERVER.Realm.Adapter.out.Jpa.RepositoryAdapter;

import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.Entities.RealmEntity;
import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.SpringDataRepo.RealmJpaRepository;
import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.mapper.RealmMapper;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.Model.RealmKey;
import com.example.IAM_SERVER.Realm.Domain.Port.Database.RealmDatabasePort;


import com.example.IAM_SERVER.Realm.Exceptions.RealmKeyAlreadyExistsException;
import com.example.IAM_SERVER.Realm.Utility.DatabaseExceptionUtils;
import lombok.RequiredArgsConstructor;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RealmJpaAdapter implements RealmDatabasePort {

    private static final String REALM_KEY_CONSTRAINT =
            "uk_realm_realm_key";

    private final RealmJpaRepository realmJpaRepository;

    @Override
    @Transactional
    public Realm save(Realm realm) {

        try {

            // 1. Convert domain object into JPA entity
            RealmEntity realmEntity = RealmMapper.toEntity(realm);

            // 2. Persist entity using Hibernate
            RealmEntity savedEntity =
                    realmJpaRepository.saveAndFlush(realmEntity);

            // 3. Convert persisted entity back into domain object
            return RealmMapper.toDomain(savedEntity);

        } catch (DataIntegrityViolationException exception) {

            if (DatabaseExceptionUtils.hasConstraintViolation(
                    exception,
                    REALM_KEY_CONSTRAINT
            )) {
                throw new RealmKeyAlreadyExistsException("duplicate realm key exists ");
            }

            throw exception;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByRealmKey(RealmKey realmKey) {

        return realmJpaRepository.existsByRealmKey(realmKey.value());
    }
    @Override
    @Transactional(readOnly = true)
    public Optional<Realm> findById(UUID id) {

        return realmJpaRepository.findById(id)
                .map(RealmMapper::toDomain);
    }


}