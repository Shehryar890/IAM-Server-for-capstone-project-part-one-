package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.PublicKeyAuthMethodadapters;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyValidator;
import org.springframework.stereotype.Component;

import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;

@Component
public final class RsaClientPublicKeyValidator
        implements ClientPublicKeyValidator {

    private static final int MINIMUM_RSA_KEY_SIZE = 3072;

    @Override
    public ClientPublicKey validate(
            PublicKey publicKey,
            ClientPublicKeySupportedAlgorithm algorithm
    ) {

        if (publicKey == null || algorithm == null) {
            throw new ClientDomainException(
                    "INVALID_PUBLIC_KEY_VALIDATION_INPUT",
                    "Public key and signing algorithm are required."
            );
        }

        String algorithmCode = algorithm.getCode();

        if (!algorithmCode.equals("RS256")
                && !algorithmCode.equals("RS384")
                && !algorithmCode.equals("RS512")) {

            throw new ClientDomainException(
                    "UNSUPPORTED_RSA_SIGNING_ALGORITHM",
                    "Unsupported RSA signing algorithm: " + algorithmCode
            );
        }

        if (!(publicKey instanceof RSAPublicKey rsaPublicKey)) {

            throw new ClientDomainException(
                    "INVALID_RSA_PUBLIC_KEY_TYPE",
                    "The selected algorithm requires an RSA public key."
            );
        }

        if (rsaPublicKey.getModulus().bitLength() < MINIMUM_RSA_KEY_SIZE) {

            throw new ClientDomainException(
                    "RSA_PUBLIC_KEY_TOO_SMALL",
                    "RSA public key must be at least 3072 bits."
            );
        }

        return ClientPublicKey.create(publicKey);
    }
}