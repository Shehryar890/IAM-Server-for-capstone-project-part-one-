package com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientPublicKeySupportedAlgorithm;

import java.security.PublicKey;

public interface ClientPublicKeyValidator {

    ClientPublicKey validate(
            PublicKey publicKey,
            ClientPublicKeySupportedAlgorithm algorithm
    );
}