package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Mapper;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKey;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientPublicKeyAuthentication;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeyAuthenticationEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.ClientPublicKeySupportedAlgorithmEntity;
import com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities.PrivateClientAuthenticationEntity;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.PublicKey;

@Component
@RequiredArgsConstructor
public class ClientPublicKeyAuthenticationMapper {

    private final ClientPublicKeyPemConverter pemConverter;

    // Domain -> Entity
    public ClientPublicKeyAuthenticationEntity toEntity(
            ClientPublicKeyAuthentication domain,
            PrivateClientAuthenticationEntity clientAuthentication,
            ClientPublicKeySupportedAlgorithmEntity supportedAlgorithm
    ) {

        ClientPublicKeyAuthenticationEntity entity =
                new ClientPublicKeyAuthenticationEntity();

        entity.setClientAuthentication(clientAuthentication);
        entity.setKeyId(domain.getKeyId());
        entity.setSupportedAlgorithm(supportedAlgorithm);

        String publicKeyPem = pemConverter.encode(
                domain.getPublicKey().getPublicKey()
        );

        entity.setPublicKey(publicKeyPem);

        return entity;
    }

    // Entity -> Domain
    public ClientPublicKeyAuthentication toDomain(
            ClientPublicKeyAuthenticationEntity entity
    ) {

        PublicKey publicKey = pemConverter.decode(
                entity.getPublicKey()
        );

        return ClientPublicKeyAuthentication.reconstitute(
                entity.getKeyId(),
                entity.getClientAuthentication().getId(),
                entity.getSupportedAlgorithm().getId(),
                ClientPublicKey.create(publicKey)
        );
    }
}