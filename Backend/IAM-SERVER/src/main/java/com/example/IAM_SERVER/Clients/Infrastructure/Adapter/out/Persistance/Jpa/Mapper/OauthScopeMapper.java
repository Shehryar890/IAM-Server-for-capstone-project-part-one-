
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;


import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;
import org.springframework.stereotype.Component;

@Component
public class OauthScopeMapper {

    public OauthScope toDomain(OauthScopeEntity entity) {

        return OauthScope.reconstitute(
                entity.getId(),
                entity.getCode(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }
}
