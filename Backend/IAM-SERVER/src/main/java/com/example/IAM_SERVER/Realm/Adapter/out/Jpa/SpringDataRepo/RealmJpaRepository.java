package com.example.IAM_SERVER.Realm.Adapter.out.Jpa.SpringDataRepo;


import com.example.IAM_SERVER.Realm.Adapter.out.Jpa.Entities.RealmEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RealmJpaRepository extends JpaRepository<RealmEntity, UUID> {

    boolean existsByRealmKey(String realmKey);

}