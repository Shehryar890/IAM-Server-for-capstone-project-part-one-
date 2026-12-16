package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.SecretTokenMethod;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientSecretAuthPort.ClientSecretHasher;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.SecretHash;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public final class Argon2ClientSecretHasher implements ClientSecretHasher {

    private final Argon2PasswordEncoder passwordEncoder;

    public Argon2ClientSecretHasher() {
        this.passwordEncoder =
                Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    @Override
    public SecretHash hash(String rawSecret) {

        if (rawSecret == null || rawSecret.isBlank()) {
            throw new ClientDomainException(
                    "INVALID_CLIENT_SECRET",
                    "Client secret cannot be empty."
            );
        }

        String encodedHash = passwordEncoder.encode(rawSecret);

        return new SecretHash(encodedHash);
    }

    @Override
    public boolean matches(String rawSecret, SecretHash storedHash) {

        if (rawSecret == null || storedHash == null) {
            return false;
        }

        return passwordEncoder.matches(
                rawSecret,
                storedHash.value()
        );
    }
}