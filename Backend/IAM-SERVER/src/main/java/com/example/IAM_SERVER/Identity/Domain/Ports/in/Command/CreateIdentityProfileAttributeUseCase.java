package com.example.IAM_SERVER.Identity.Domain.Ports.in.Command;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Dto.in.command.CreateIdentityProfileAttributeServiceCommand;

public interface CreateIdentityProfileAttributeUseCase {

    IdentityProfileAttributeDefinition create(
            CreateIdentityProfileAttributeServiceCommand command
    );
}