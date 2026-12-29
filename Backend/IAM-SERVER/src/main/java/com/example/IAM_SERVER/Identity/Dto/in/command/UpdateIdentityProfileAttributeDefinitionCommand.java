package com.example.IAM_SERVER.Identity.Dto.in.command;

import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;

import java.util.UUID;

public record UpdateIdentityProfileAttributeDefinitionCommand (
        UUID realmId,
        UUID attributeDefinitionId,
        String name,
        boolean required,
        boolean uniqueValue,
        EditableBy editableBy

) {}