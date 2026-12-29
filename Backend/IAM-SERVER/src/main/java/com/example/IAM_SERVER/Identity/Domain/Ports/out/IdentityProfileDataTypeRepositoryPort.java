package com.example.IAM_SERVER.Identity.Domain.Ports.out;


import java.util.UUID;

public interface IdentityProfileDataTypeRepositoryPort {

    boolean existsById(UUID dataTypeId);

}
