package com.example.IAM_SERVER.Realm.Adapter.Jpa.mapper;


import com.example.IAM_SERVER.Realm.Adapter.Jpa.Entities.RealmEntity;
import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.ValueObjects.RealmKey;

public class RealmMapper {

    private RealmMapper() {
        // Utility class
    }

    // Domain -> JPA Entity
    public static RealmEntity toEntity(Realm realm) {

        RealmEntity entity = RealmEntity.create();

        entity.setName(realm.getName());
        entity.setRealmKey(realm.getRealmKey().value());
        entity.setDescription(realm.getDescription());
        entity.setEnabled(realm.isEnabled());

        return entity;
    }

    // JPA Entity -> Domain
    public static Realm toDomain(RealmEntity entity) {

        return Realm.reconstitute(
                entity.getRealmId(),
                entity.getName(),
                new RealmKey(entity.getRealmKey()),
                entity.getDescription(),
                entity.isEnabled(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
