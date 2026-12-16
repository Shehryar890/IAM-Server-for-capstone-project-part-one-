package com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;

import java.util.UUID;

public interface AuthMethodFactory {

    ClientAuthenticationMethod create(
            ClientAuthenticationRequest input,
            UUID clientAuthenticationId
    );
}