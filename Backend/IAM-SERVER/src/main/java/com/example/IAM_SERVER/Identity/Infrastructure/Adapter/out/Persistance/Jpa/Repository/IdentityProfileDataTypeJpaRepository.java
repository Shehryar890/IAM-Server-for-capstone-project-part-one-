package com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Repository;


import com.example.IAM_SERVER.Identity.Infrastructure.Adapter.out.Persistance.Jpa.Entities.IdentityProfileDataTypeEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IdentityProfileDataTypeJpaRepository
        extends JpaRepository<IdentityProfileDataTypeEntity, UUID> {

}
