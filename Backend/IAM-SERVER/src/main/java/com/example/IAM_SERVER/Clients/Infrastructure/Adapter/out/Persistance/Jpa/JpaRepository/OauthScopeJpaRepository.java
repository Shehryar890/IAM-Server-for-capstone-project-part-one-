
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.JpaRepository;

import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.OauthScopeEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OauthScopeJpaRepository
        extends JpaRepository<OauthScopeEntity, UUID> {
}
