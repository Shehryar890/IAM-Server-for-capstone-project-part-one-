package com.example.IAM_SERVER.Realm.Dtos.ServiceLayerin;

public record RegisterRealmCommand(
        String name,
        String realmKey,
        String description
) {
}