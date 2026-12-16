package com.example.IAM_SERVER.Clients.Domain.port.out.ClientSecretAuthPort;

import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;

public interface ClientSecretHasher  {

    SecretHash hash(String rawSecret);

    boolean matches(String rawSecret, SecretHash storedHash);
}