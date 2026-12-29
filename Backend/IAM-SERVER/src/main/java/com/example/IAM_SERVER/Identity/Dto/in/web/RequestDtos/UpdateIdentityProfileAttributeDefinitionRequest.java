package com.example.IAM_SERVER.Identity.Dto.in.web.RequestDtos;


import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateIdentityProfileAttributeDefinitionRequest(

        @NotNull
        UUID realmId,

        @NotBlank
        String name,

        boolean required,

        boolean uniqueValue,

        @NotNull
        EditableBy editableBy

) {}