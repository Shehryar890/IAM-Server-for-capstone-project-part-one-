package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.AuthMethodType;
import org.springframework.stereotype.Component;

@Component
public final class AuthMethodFactorySelector {

    private final ClientPublicKeyAuthMethodFactory publicKeyFactory;
    private final SecretTokenAuthMethodFactory secretTokenFactory;

    public AuthMethodFactorySelector(
            ClientPublicKeyAuthMethodFactory publicKeyFactory,
            SecretTokenAuthMethodFactory secretTokenFactory
    ) {
        this.publicKeyFactory = publicKeyFactory;
        this.secretTokenFactory = secretTokenFactory;
    }

    public AuthMethodFactory getFactory(AuthMethodType type) {

        if (type == AuthMethodType.PRIVATE_KEY_JWT) {
            return publicKeyFactory;
        }

        if (type == AuthMethodType.CLIENT_SECRET_BASIC) {
            return secretTokenFactory;
        }

        throw new ClientDomainException(
                "Unsupported authentication method type"
        );

    }
}