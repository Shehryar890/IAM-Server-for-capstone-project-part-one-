package com.example.IAM_SERVER.Identity.Dto.in.command;

import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;

import java.util.UUID;

public record CreateIdentityProfileAttributeServiceCommand(

        UUID realmId,

        UUID dataTypeId,

        String name,

        boolean required,

        boolean uniqueValue,

        EditableBy editableBy

) {}