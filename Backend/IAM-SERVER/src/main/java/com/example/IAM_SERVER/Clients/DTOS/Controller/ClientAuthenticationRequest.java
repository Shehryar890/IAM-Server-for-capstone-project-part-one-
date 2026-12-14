package com.example.IAM_SERVER.Clients.DTOS.Controller;

import java.util.UUID;

public record ClientAuthenticationRequest(

        // Public-key authentication fields
        String keyId,
        UUID supportedAlgorithmId,
        String publicKeyPem,

        // Secret authentication field
        String secret

) {}