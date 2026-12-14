package com.example.IAM_SERVER.Realm.appplication.services;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.Model.RealmKey;
import com.example.IAM_SERVER.Realm.Domain.Port.Database.RealmDatabasePort;
import com.example.IAM_SERVER.Realm.Domain.Port.in.RegisterRealmUseCase;


import com.example.IAM_SERVER.Realm.Dtos.ServiceLayerin.RegisterRealmCommand;
import com.example.IAM_SERVER.Realm.Exceptions.RealmKeyAlreadyExistsException;
import com.example.IAM_SERVER.Realm.Logging.CreateRealmUsecaseLogging.TrackRealmRegistration;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterRealmService implements RegisterRealmUseCase {

    private final RealmDatabasePort realmDatabasePort;

    @Override
    @TrackRealmRegistration
    @Transactional
    public Realm execute(RegisterRealmCommand command) {

        // 1. Create and validate the RealmKey value object
        RealmKey realmKey = new RealmKey(command.realmKey());

        // 2. Check whether the realm key already exists
        boolean realmKeyExists =
                realmDatabasePort.existsByRealmKey(realmKey);

        if (realmKeyExists) {
            throw new RealmKeyAlreadyExistsException("realm key already exisits");
        }

        // 3. Create the Realm domain object
        Realm realm = Realm.create(
                command.name(),
                realmKey,
                command.description()
        );

        // 4. Persist the realm
        // Adapter handles duplicate-key violations caused by concurrent requests
        return realmDatabasePort.save(realm);
    }
}