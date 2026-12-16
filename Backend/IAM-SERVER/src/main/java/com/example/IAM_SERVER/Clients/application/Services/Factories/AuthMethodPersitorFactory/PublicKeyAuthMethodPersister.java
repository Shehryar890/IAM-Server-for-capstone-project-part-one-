package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;

import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientPublicKeyAuthenticationRepositoryPort;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PublicKeyAuthMethodPersister implements AuthMethodPersister {

    private final ClientPublicKeyAuthenticationRepositoryPort repositoryPort;

    @Override
    public void save(ClientAuthenticationMethod authenticationMethod) {

        if (!(authenticationMethod instanceof ClientPublicKeyAuthentication authentication)) {
            throw new ClientDomainException(
                    "Invalid authentication method. Expected public key authentication."
            );
        }

        repositoryPort.save(authentication);
    }
}