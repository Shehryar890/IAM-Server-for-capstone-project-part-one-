package com.example.IAM_SERVER.Realm.Domain.Model;



import com.example.IAM_SERVER.Realm.Exceptions.RealmDomainValidationException;


import java.time.Instant;
import java.util.UUID;

public class Realm {

    private final UUID realmId;

    private String name;
    private RealmKey realmKey;
    private String description;
    private boolean enabled;

    private final Instant createdAt;
    private final Instant updatedAt;

    private Realm(
            UUID realmId,
            String name,
            RealmKey realmKey,
            String description,
            boolean enabled,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.realmId = realmId;
        this.name = validateName(name);
        this.realmKey = validateRealmKey(realmKey);
        this.description = validateDescription(description);
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Factory method for creating a new Realm
    public static Realm create(
            String name,
            RealmKey realmKey,
            String description
    ) {
        return new Realm(
                null,
                name,
                realmKey,
                description,
                true,
                null,
                null
        );
    }

    // Factory method for reconstructing an existing Realm
    public static Realm reconstitute(
            UUID realmId,
            String name,
            RealmKey realmKey,
            String description,
            boolean enabled,
            Instant createdAt,
            Instant updatedAt
    ) {
        if (realmId == null) {
            throw new RealmDomainValidationException(
                    "Realm ID cannot be null"
            );
        }

        if (createdAt == null) {
            throw new RealmDomainValidationException
            (
                    "Realm creation timestamp cannot be null"
            );
        }

        if (updatedAt == null) {
            throw new RealmDomainValidationException(
                    "Realm update timestamp cannot be null"
            );
        }

        return new Realm(
                realmId,
                name,
                realmKey,
                description,
                enabled,
                createdAt,
                updatedAt
        );
    }

    // Business operations

    public void rename(String name) {
        this.name = validateName(name);
    }

    public void changeRealmKey(RealmKey realmKey) {
        this.realmKey = validateRealmKey(realmKey);
    }

    public void changeDescription(String description) {
        this.description = validateDescription(description);
    }

    public void enable() {
        this.enabled = true;
    }

    public void disable() {
        this.enabled = false;
    }

    // Business invariant validation

    private static String validateName(String name) {

        if (name == null || name.isBlank()) {
            throw new RealmDomainValidationException
           (
                    "Realm name cannot be null or blank"
            );
        }


        return name;
    }

    private static RealmKey validateRealmKey(RealmKey realmKey) {

        if (realmKey == null) {
            throw new RealmDomainValidationException(

                    "Realm key cannot be null"
            );
        }

        return realmKey;
    }

    private static String validateDescription(String description) {

        if (description == null) {
            return null;
        }

        if (description.isBlank()) {
            throw new RealmDomainValidationException(

                    "Realm description cannot be blank"
            );
        }

        if (description.length() > 500) {
            throw new RealmDomainValidationException(

                    "Realm description cannot exceed 500 characters"
            );
        }

        return description;
    }
//public boolean isenabled(){
//        if(this.enabled){
//            return true;
//        }
//        else{
//            return false;
////
//        }}
    // Read-only accessors

    public UUID getRealmId() {
        return realmId;
    }

    public String getName() {
        return name;
    }

    public RealmKey getRealmKey() {
        return realmKey;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
