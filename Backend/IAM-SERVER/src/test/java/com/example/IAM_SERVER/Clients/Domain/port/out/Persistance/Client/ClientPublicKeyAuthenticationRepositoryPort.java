package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKeyAuthentication;

import java.util.Optional;
import java.util.UUID;

public interface ClientPublicKeyAuthenticationRepositoryPort {

    ClientPublicKeyAuthentication save(
            ClientPublicKeyAuthentication authentication
    );

    Optional<ClientPublicKeyAuthentication> findByClientAuthenticationId(
            UUID clientAuthenticationId
    );

    Optional<ClientPublicKeyAuthentication> findByKeyId(String keyId);

    boolean existsByClientAuthenticationId(UUID clientAuthenticationId);

    boolean existsByKeyId(String keyId);

    void deleteByClientAuthenticationId(UUID clientAuthenticationId);
}