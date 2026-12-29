package com.example.IAM_SERVER.Identity.Domain.Ports.in.Command;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Dto.in.command.UpdateIdentityProfileAttributeDefinitionCommand;

public interface UpdateIdentityProfileAttributeDefinitionUseCase {

    IdentityProfileAttributeDefinition execute(
            UpdateIdentityProfileAttributeDefinitionCommand command
    );
}