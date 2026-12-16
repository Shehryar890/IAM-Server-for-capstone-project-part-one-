
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.SecretTokenAuthMethodEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import org.springframework.stereotype.Component;

@Component
public class SecretTokenAuthMethodMapper {

    public SecretTokenAuthMethodEntity toEntity(
            SecretTokenAuthMethod domain,
            PrivateClientAuthenticationEntity clientAuthentication
    ) {
        SecretTokenAuthMethodEntity entity =
                new SecretTokenAuthMethodEntity();

        entity.setClientAuthentication(clientAuthentication);

        entity.setSecretHash(
                domain.getSecretHash().value()
        );

        return entity;
    }

    public SecretTokenAuthMethod toDomain(
            SecretTokenAuthMethodEntity entity
    ) {
        SecretHash secretHash = new SecretHash(
                entity.getSecretHash()
        );

        return SecretTokenAuthMethod.reconstitute(
                entity.getId(),
                entity.getClientAuthentication().getId(),
                secretHash,
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
