package com.example.IAM_SERVER.Identity.Dto.in.command;


import java.util.UUID;

public record DeleteIdentityProfileAttributeDefinitionCommand(
        UUID realmId,
        UUID attributeDefinitionId
) {}
