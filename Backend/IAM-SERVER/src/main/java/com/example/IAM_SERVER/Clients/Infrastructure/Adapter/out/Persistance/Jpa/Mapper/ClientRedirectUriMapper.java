
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientRedirectUriEntity;

import org.springframework.stereotype.Component;

@Component
public class ClientRedirectUriMapper {

    public ClientRedirectUriEntity toEntity(
            ClientRedirectUri domain,
            ClientEntity clientEntity
    ) {

        ClientRedirectUriEntity entity =
                ClientRedirectUriEntity.create();

        entity.setClient(clientEntity);
        entity.setRedirectUri(domain.getRedirectUri().value());

        return entity;
    }


    public ClientRedirectUri toDomain(
            ClientRedirectUriEntity entity
    ) {

        return ClientRedirectUri.reconstitute(
                entity.getId(),
                entity.getClient().getId(),
                new RedirectUri(entity.getRedirectUri()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
