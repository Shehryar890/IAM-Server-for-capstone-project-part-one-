package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.Client;

import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientEntity toEntity(Client client) {

        ClientEntity entity = ClientEntity.create();

        entity.setRealmId(client.getRealmId());
        entity.setClientId(client.getClientId());
        entity.setName(client.getName());
        entity.setClientType(client.getClientType());

        return entity;
    }

    public Client toDomain(ClientEntity entity) {

        return Client.reconstitute(
                entity.getId(),
                entity.getRealmId(),
                entity.getClientId(),
                entity.getName(),
                entity.getClientType(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}