package com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos;

import java.util.UUID;

public record CreateIdentityProfileAttributeResponse(
        UUID attributeDefinitionId,
        String name,
        boolean uniqueValue
) {}