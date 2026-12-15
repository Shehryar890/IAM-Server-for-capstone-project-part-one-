package com.example.IAM_SERVER.Clients.DTOS.Controller;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientType;

import java.util.List;
import java.util.UUID;

public record CreateClientRequest(

        UUID realmId,

        String clientId,

        String name,

        ClientType clientType,

        List<String> redirectUris,

        List<UUID> scopes,

        // Identifies the selected authentication method
        UUID authenticationMethodId,

        // Contains only authentication configuration fields
        ClientAuthenticationRequest authenticationMethodData

) {
}