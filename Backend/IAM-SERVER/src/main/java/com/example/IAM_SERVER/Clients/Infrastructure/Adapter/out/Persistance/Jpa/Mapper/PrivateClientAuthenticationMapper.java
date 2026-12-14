
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.PrivateClientAuthentication;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationMethodEntity;

import org.springframework.stereotype.Component;

@Component
public class PrivateClientAuthenticationMapper {

    public PrivateClientAuthenticationEntity toEntity(
            PrivateClientAuthentication domain,
            ClientEntity client,
            PrivateClientAuthenticationMethodEntity authenticationMethod
    ) {

        PrivateClientAuthenticationEntity entity =
                new PrivateClientAuthenticationEntity();

        entity.setClient(client);
        entity.setAuthenticationMethod(authenticationMethod);

        return entity;
    }

    public PrivateClientAuthentication toDomain(
            PrivateClientAuthenticationEntity entity
    ) {

        return PrivateClientAuthentication.reconstitute(
                entity.getId(),
                entity.getClient().getId(),
                entity.getAuthenticationMethod().getId(),
                entity.getCreatedAt()
        );
    }
}
