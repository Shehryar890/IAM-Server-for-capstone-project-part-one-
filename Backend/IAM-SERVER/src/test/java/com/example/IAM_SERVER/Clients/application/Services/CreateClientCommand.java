package com.example.IAM_SERVER.Clients.application.Services;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.ClientType;

import java.util.List;
import java.util.UUID;

public record CreateClientCommand(
        UUID realmId,
        String clientId,
        String name,
        ClientType clientType,
        List<String> redirectUris,
        List<UUID> scopeIds,
        UUID authenticationMethodId,
        ClientAuthenticationRequest authenticationmethoddata
) {}