package com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts;

import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;

import java.security.PublicKey;

public interface ClientPublicKeyValidator {

    ClientPublicKey validate(
            PublicKey publicKey,
            ClientPublicKeySupportedAlgorithm algorithm
    );
}