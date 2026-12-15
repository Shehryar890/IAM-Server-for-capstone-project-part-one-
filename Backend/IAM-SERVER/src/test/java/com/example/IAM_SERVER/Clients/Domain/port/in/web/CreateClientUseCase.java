package com.example.IAM_SERVER.Clients.Domain.port.in.web;

import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.Client;
import com.example.IAM_SERVER.Clients.application.Services.CreateClientCommand;

public interface CreateClientUseCase {

    Client execute(CreateClientCommand command);

}