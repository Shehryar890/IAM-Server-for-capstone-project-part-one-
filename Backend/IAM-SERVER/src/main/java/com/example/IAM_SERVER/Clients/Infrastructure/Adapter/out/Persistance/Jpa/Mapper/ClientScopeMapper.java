package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientScope;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientScopeEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;
import org.springframework.stereotype.Component;

@Component
public class ClientScopeMapper {

    // Domain -> JPA Entity
    public ClientScopeEntity toEntity(
            ClientScope domain,
            ClientEntity client,
            OauthScopeEntity scope
    ) {

        ClientScopeEntity entity = new ClientScopeEntity();

        entity.setClient(client);
        entity.setScope(scope);

        return entity;
    }

    // JPA Entity -> Domain
    public ClientScope toDomain(ClientScopeEntity entity) {

        return ClientScope.reconstitute(
                entity.getId(),
                entity.getClient().getId(),
                entity.getScope().getId(),
                entity.getCreatedAt()
        );
    }
}