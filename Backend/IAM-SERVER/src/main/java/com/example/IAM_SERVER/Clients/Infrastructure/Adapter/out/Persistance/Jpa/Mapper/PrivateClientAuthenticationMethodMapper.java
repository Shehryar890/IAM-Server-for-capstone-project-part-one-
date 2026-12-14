package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.PrivateClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationMethodEntity;
import org.springframework.stereotype.Component;

@Component
public class PrivateClientAuthenticationMethodMapper {

    public PrivateClientAuthenticationMethod toDomain(
            PrivateClientAuthenticationMethodEntity entity
    ) {
        return PrivateClientAuthenticationMethod.reconstitute(
                entity.getId(),
                entity.getCode(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}