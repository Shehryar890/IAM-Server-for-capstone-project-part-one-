package com.example.IAM_SERVER.Clients.application.Services.AuthMethodPersitorFactory;

import com.example.IAM_SERVER.Clients.application.Services.Factories.ClientAuthenticationMethod;

public interface AuthMethodPersister {

    void save(ClientAuthenticationMethod authenticationMethod);
}