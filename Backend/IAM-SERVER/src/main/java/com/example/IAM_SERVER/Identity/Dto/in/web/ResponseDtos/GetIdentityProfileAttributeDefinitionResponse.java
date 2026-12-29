
package com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos;



import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;

import java.util.UUID;

public record GetIdentityProfileAttributeDefinitionResponse(
        UUID attributeDefinitionId,
        String name,
        boolean required,
        boolean uniqueValue,
        EditableBy editableBy
) {}
