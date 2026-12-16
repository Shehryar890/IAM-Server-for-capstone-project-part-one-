
package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;

import java.util.Optional;
import java.util.UUID;

public interface SecretTokenAuthMethodRepositoryPort {

    SecretTokenAuthMethod save(
            SecretTokenAuthMethod secretTokenAuthMethod
    );

    Optional<SecretTokenAuthMethod> findByClientAuthenticationId(
            UUID clientAuthenticationId
    );

    boolean existsByClientAuthenticationId(
            UUID clientAuthenticationId
    );

    void deleteByClientAuthenticationId(
            UUID clientAuthenticationId
    );
}
