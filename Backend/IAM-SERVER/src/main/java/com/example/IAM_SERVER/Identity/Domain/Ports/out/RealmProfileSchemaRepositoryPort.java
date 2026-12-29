package com.example.IAM_SERVER.Identity.Domain.Ports.out;

import java.util.Optional;
import java.util.UUID;

public interface RealmProfileSchemaRepositoryPort {

    UUID save(UUID realmId);

    Optional<UUID> findSchemaIdByRealmId(UUID realmId);

    boolean existsByRealmId(UUID realmId);
}