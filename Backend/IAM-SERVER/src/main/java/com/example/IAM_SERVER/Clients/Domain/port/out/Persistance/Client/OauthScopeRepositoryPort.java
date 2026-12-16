
package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;



import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OauthScopeRepositoryPort {

    Optional<OauthScope> findById(UUID id);
    List<OauthScope> findAllByIds(List<UUID> scopeIds);
}
