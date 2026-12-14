package com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts;

import java.security.PublicKey;

public interface ClientPublicKeyPemConverter {

    PublicKey decode(String pem);

    String encode(PublicKey publicKey);
}