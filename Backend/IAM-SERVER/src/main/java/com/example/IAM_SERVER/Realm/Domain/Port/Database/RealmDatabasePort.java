package com.example.IAM_SERVER.Realm.Domain.Port.Database;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.Model.RealmKey;

import java.util.Optional;
import java.util.UUID;

public interface RealmDatabasePort {

    Realm save(Realm realm);
    boolean existsByRealmKey(RealmKey realmKey);
    Optional<Realm> findById(UUID id);


}