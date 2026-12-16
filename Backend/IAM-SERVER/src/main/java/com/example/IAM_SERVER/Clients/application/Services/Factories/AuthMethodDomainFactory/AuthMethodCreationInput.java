package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory;

import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;

import java.util.UUID;

public record AuthMethodCreationInput(

        // Public key authentication fields
        String keyId,
        UUID supportedAlgorithmId,
        ClientPublicKey publicKey,

        // Secret authentication fields
        UUID clientAuthenticationId,
        SecretHash secretHash

) {
}