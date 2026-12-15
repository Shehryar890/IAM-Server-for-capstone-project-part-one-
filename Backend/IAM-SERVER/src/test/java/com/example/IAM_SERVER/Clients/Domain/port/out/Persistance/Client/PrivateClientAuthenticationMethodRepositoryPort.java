package com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.AuthMethodType;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.PrivateClientAuthenticationMethod;

import java.util.Optional;
import java.util.UUID;

public interface PrivateClientAuthenticationMethodRepositoryPort {


    Optional<AuthMethodType> findTypeById(UUID id);
}