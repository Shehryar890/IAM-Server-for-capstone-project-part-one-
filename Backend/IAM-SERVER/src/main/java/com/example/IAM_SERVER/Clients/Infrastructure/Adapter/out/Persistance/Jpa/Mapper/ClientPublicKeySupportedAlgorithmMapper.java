
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;

import org.springframework.stereotype.Component;

@Component
public class ClientPublicKeySupportedAlgorithmMapper {

    public ClientPublicKeySupportedAlgorithm toDomain(
            ClientPublicKeySupportedAlgorithmEntity entity
    ) {
        return ClientPublicKeySupportedAlgorithm.reconstitute(
                entity.getId(),
                entity.getCode(),
                entity.getDescription()
        );
    }
}
