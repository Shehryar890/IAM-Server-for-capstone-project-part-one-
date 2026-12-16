package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;

import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.SecretTokenAuthMethodRepositoryPort;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecretTokenAuthMethodPersister implements AuthMethodPersister {

    private final SecretTokenAuthMethodRepositoryPort repositoryPort;

    @Override
    public void save(ClientAuthenticationMethod authenticationMethod) {

        if (!(authenticationMethod instanceof SecretTokenAuthMethod authentication)) {
            throw new ClientDomainException(
                    "Invalid authentication method. Expected secret token authentication."
            );
        }

        repositoryPort.save(authentication);
    }
}