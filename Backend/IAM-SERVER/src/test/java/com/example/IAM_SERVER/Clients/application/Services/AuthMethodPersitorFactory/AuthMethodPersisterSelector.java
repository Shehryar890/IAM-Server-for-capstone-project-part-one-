package com.example.IAM_SERVER.Clients.Infrastructure.Persistance.Jpa.AuthMethodPersitorFactory;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.AuthMethodType;
import com.example.IAM_SERVER.Clients.application.Services.AuthMethodPersitorFactory.AuthMethodPersister;
import com.example.IAM_SERVER.Clients.application.Services.AuthMethodPersitorFactory.PublicKeyAuthMethodPersister;
import com.example.IAM_SERVER.Clients.application.Services.AuthMethodPersitorFactory.SecretTokenAuthMethodPersister;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthMethodPersisterSelector {

    private final PublicKeyAuthMethodPersister publicKeyPersister;
    private final SecretTokenAuthMethodPersister secretTokenPersister;

    public AuthMethodPersister getPersister(AuthMethodType type) {

        return switch (type) {

            case PRIVATE_KEY_JWT -> publicKeyPersister;

            case CLIENT_SECRET_BASIC -> secretTokenPersister;
        };
    }
}