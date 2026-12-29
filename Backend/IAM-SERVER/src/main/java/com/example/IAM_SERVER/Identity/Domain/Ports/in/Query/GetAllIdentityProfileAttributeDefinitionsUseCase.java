
package com.example.IAM_SERVER.Identity.Domain.Ports.in.Query;

import com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos.GetIdentityProfileAttributeDefinitionResponse;

import java.util.List;
import java.util.UUID;

public interface GetAllIdentityProfileAttributeDefinitionsUseCase {

    List<GetIdentityProfileAttributeDefinitionResponse> execute(UUID realmId);
}
