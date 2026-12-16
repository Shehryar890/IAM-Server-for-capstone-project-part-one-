package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory;

import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;

public interface AuthMethodPersister {

    void save(ClientAuthenticationMethod authenticationMethod);
}