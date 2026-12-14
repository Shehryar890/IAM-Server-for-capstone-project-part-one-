package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.PublicKeyAuthMethodadapters;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.port.out.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;
import org.springframework.stereotype.Component;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Component
public final class RsaClientPublicKeyPemConverter
        implements ClientPublicKeyPemConverter {

    private static final String PEM_HEADER =
            "-----BEGIN PUBLIC KEY-----";

    private static final String PEM_FOOTER =
            "-----END PUBLIC KEY-----";

    private static final int MAXIMUM_PEM_LENGTH = 16_384;

    @Override
    public PublicKey decode(String pem) {

        if (pem == null || pem.isBlank()) {
            throw new ClientDomainException(
                    "EMPTY_PUBLIC_KEY_PEM",
                    "Public key PEM cannot be empty."
            );
        }

        if (pem.length() > MAXIMUM_PEM_LENGTH) {
            throw new ClientDomainException(
                    "PUBLIC_KEY_PEM_TOO_LARGE",
                    "Public key PEM exceeds the maximum allowed size."
            );
        }

        String normalizedPem = pem.trim();

        if (!normalizedPem.startsWith(PEM_HEADER)
                || !normalizedPem.endsWith(PEM_FOOTER)) {

            throw new ClientDomainException(
                    "INVALID_PUBLIC_KEY_PEM_STRUCTURE",
                    "Invalid public key PEM structure."
            );
        }

        String base64Content = normalizedPem
                .substring(
                        PEM_HEADER.length(),
                        normalizedPem.length() - PEM_FOOTER.length()
                )
                .replaceAll("\\s", "");

        if (base64Content.isEmpty()) {
            throw new ClientDomainException(
                    "EMPTY_PUBLIC_KEY_PEM_CONTENT",
                    "Public key PEM contains no key data."
            );
        }

        try {

            byte[] decodedBytes =
                    Base64.getDecoder().decode(base64Content);

            X509EncodedKeySpec keySpec =
                    new X509EncodedKeySpec(decodedBytes);

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");

            return keyFactory.generatePublic(keySpec);

        } catch (Exception exception) {

            throw new ClientDomainException(
                    "INVALID_RSA_PUBLIC_KEY_PEM",
                    "Invalid RSA public key PEM."
            );
        }
    }

    @Override
    public String encode(PublicKey publicKey) {

        if (publicKey == null
                || !"RSA".equalsIgnoreCase(publicKey.getAlgorithm())) {

            throw new ClientDomainException(
                    "INVALID_RSA_PUBLIC_KEY",
                    "A valid RSA public key is required."
            );
        }

        String base64 = Base64.getMimeEncoder(
                64,
                new byte[]{'\n'}
        ).encodeToString(publicKey.getEncoded());

        return PEM_HEADER + "\n"
                + base64 + "\n"
                + PEM_FOOTER;
    }
}