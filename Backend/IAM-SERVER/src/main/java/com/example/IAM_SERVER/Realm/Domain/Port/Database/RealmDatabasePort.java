package com.example.IAM_SERVER.Realm.Domain.Port.Database;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;

public interface RealmDatabasePort {

    Realm save(Realm realm);
    boolean existsByRealmKey(com.example.IAM_SERVER.Realm.Domain.ValueObjects.RealmKey realmKey);

}