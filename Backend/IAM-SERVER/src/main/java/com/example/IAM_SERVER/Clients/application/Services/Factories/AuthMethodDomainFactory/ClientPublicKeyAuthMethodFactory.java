package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientPublicKeySupportedAlgorithm;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyValidator;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.ClientPublicKeySupportedAlgorithmRepositoryPort;
import org.springframework.stereotype.Component;

import java.security.PublicKey;
import java.util.UUID;
@Component
public final class ClientPublicKeyAuthMethodFactory
        implements AuthMethodFactory {

    private final ClientPublicKeySupportedAlgorithmRepositoryPort algorithmRepository;
    private final ClientPublicKeyPemConverter pemConverter;
    private final ClientPublicKeyValidator publicKeyValidator;

    public ClientPublicKeyAuthMethodFactory(
            ClientPublicKeySupportedAlgorithmRepositoryPort  algorithmRepository,
            ClientPublicKeyPemConverter pemConverter,
            ClientPublicKeyValidator publicKeyValidator
    ) {
        this.algorithmRepository = algorithmRepository;
        this.pemConverter = pemConverter;
        this.publicKeyValidator = publicKeyValidator;
    }

    @Override
    public ClientAuthenticationMethod create(
            ClientAuthenticationRequest input,
            UUID clientAuthenticationId
    ) {

        validateInput(input);
        validateClientAuthenticationId(clientAuthenticationId);
        validatePublicKeyFields(input);

        ClientPublicKeySupportedAlgorithm algorithm =
                algorithmRepository.findById(input.supportedAlgorithmId())
                        .orElseThrow(() ->
                                new ClientDomainException(
                                        "Supported algorithm does not exist"
                                )
                        );

        PublicKey decodedKey =
                pemConverter.decode(input.publicKeyPem());

        ClientPublicKey clientPublicKey =
                publicKeyValidator.validate(decodedKey, algorithm);

        return ClientPublicKeyAuthentication.create(
                clientAuthenticationId,
                input.keyId(),
                algorithm.getId(),
                clientPublicKey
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

    private void validatePublicKeyFields(ClientAuthenticationRequest input) {

        if (input.keyId() == null
                || input.supportedAlgorithmId() == null
                || input.publicKeyPem() == null) {

            throw new ClientDomainException(
                    "Required public-key authentication fields cannot be null"
            );
        }
    }
}