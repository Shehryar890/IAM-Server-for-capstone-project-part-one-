package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientSecretAuthPort.ClientSecretHasher;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.SecretTokenAuthMethod;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;
import org.springframework.stereotype.Component;

import java.util.UUID;
@Component
public final class SecretTokenAuthMethodFactory
        implements AuthMethodFactory {

    private final ClientSecretHasher secretHasher;

    public SecretTokenAuthMethodFactory(
            ClientSecretHasher secretHasher
    ) {
        this.secretHasher = secretHasher;
    }

    @Override
    public ClientAuthenticationMethod create(
            ClientAuthenticationRequest input,
            UUID clientAuthenticationId
    ) {

        validateInput(input);
        validateClientAuthenticationId(clientAuthenticationId);
        validateSecret(input);

        SecretHash secretHash = secretHasher.hash(input.secret());

        return SecretTokenAuthMethod.create(
                clientAuthenticationId,
                secretHash
        );
    }

    private void validateInput(ClientAuthenticationRequest input) {

        if (input == null) {
            throw new ClientDomainException(
                    "Client authentication request cannot be null"
            );
        }
    }

    private void validateClientAuthenticationId(
            UUID clientAuthenticationId
    ) {

        if (clientAuthenticationId == null) {
            throw new ClientDomainException(
                    "Client authentication ID cannot be null"
            );
        }
    }

    private void validateSecret(ClientAuthenticationRequest input) {

        if (input.secret() == null || input.secret().isBlank()) {
            throw new ClientDomainException(
                    "Client secret is required"
            );
        }
    }
}