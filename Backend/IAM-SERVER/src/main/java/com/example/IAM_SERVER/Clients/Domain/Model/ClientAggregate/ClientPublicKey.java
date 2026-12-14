package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;

import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;

public final class ClientPublicKey {

    private static final int MINIMUM_RSA_KEY_SIZE = 3072;

    private final PublicKey publicKey;

    private ClientPublicKey(PublicKey publicKey) {
        this.publicKey = validatePublicKey(publicKey);
    }

    public static ClientPublicKey create(PublicKey publicKey) {
        return new ClientPublicKey(publicKey);
    }

    private PublicKey validatePublicKey(PublicKey publicKey) {

        if (publicKey == null) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client public key cannot be null."
            );
        }

        if (!(publicKey instanceof RSAPublicKey rsaPublicKey)) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "Client public key must be an RSA public key."
            );
        }

        if (rsaPublicKey.getModulus().bitLength() < MINIMUM_RSA_KEY_SIZE) {
            throw new ClientDomainException(
                    "CLIENT_VALIDATION_FAILED",
                    "RSA public key must be at least 3072 bits."
            );
        }

        return publicKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }
}