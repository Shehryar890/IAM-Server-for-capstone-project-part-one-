package com.example.IAM_SERVER.Clients.Application.Ports;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientPublicKeySupportedAlgorithm;

import java.security.PublicKey;

public interface ClientPublicKeyValidator {

    void validate(
            PublicKey publicKey,
            ClientPublicKeySupportedAlgorithm algorithm
    );
}