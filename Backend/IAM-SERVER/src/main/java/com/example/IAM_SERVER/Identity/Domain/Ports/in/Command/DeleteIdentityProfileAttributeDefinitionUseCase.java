
package com.example.IAM_SERVER.Identity.Domain.Ports.in.Command;


import com.example.IAM_SERVER.Identity.Dto.in.command.DeleteIdentityProfileAttributeDefinitionCommand;

public interface DeleteIdentityProfileAttributeDefinitionUseCase {

    void execute(
            DeleteIdentityProfileAttributeDefinitionCommand command
    );
}