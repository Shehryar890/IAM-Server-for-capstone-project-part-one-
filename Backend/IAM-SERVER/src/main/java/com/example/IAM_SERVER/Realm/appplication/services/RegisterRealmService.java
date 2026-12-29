
package com.example.IAM_SERVER.Realm.appplication.services;

import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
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

    private final RealmProfileSchemaRepositoryPort realmProfileSchemaRepositoryPort;


    @Override
    @TrackRealmRegistration
    @Transactional
    public Realm execute(RegisterRealmCommand command) {

        // 1. Create and validate the RealmKey value object.
        RealmKey realmKey = new RealmKey(command.realmKey());


        // 2. Check whether the realm key already exists.
        boolean realmKeyExists =
                realmDatabasePort.existsByRealmKey(realmKey);

        if (realmKeyExists) {
            throw new RealmKeyAlreadyExistsException(
                    "realm key already exists"
            );
        }


        // 3. Create the Realm domain object.
        Realm realm = Realm.create(
                command.name(),
                realmKey,
                command.description()
        );


        // 4. Persist the Realm.
        // The database generates the realm ID.
        Realm savedRealm = realmDatabasePort.save(realm);


        // 5. Create the default profile schema for this Realm.
        // The schema repository receives the generated realm ID.
        realmProfileSchemaRepositoryPort.save(
                savedRealm.getRealmId()
        );


        // 6. Return the persisted Realm.
        return savedRealm;
    }
}
