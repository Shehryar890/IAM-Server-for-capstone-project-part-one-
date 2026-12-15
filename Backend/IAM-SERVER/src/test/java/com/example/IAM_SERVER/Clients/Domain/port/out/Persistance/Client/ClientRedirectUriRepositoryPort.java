package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRedirectUriRepositoryPort {

    List<ClientRedirectUri> saveAll(
            List<ClientRedirectUri> clientRedirectUris
    );

    Optional<ClientRedirectUri> findById(UUID id);

    List<ClientRedirectUri> findByClientId(UUID clientId);

    boolean existsByClientIdAndRedirectUri(
            UUID clientId,
            RedirectUri redirectUri
    );

    void deleteById(UUID id);

    void deleteAllByClientId(UUID clientId);
}