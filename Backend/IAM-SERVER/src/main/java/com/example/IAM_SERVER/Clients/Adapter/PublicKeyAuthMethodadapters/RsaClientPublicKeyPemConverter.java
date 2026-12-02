import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.port.ClientPublicKeyAuthMethodPorts.ClientPublicKeyPemConverter;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public final class RsaClientPublicKeyPemConverter
        implements ClientPublicKeyPemConverter {

    private static final String PEM_HEADER = "-----BEGIN PUBLIC KEY-----";
    private static final String PEM_FOOTER = "-----END PUBLIC KEY-----";

    @Override
    public PublicKey decode(String pem) {

        if (pem == null || pem.isBlank()) {
            throw new ClientDomainException(
                    "Public key PEM cannot be empty"
            );
        }

        try {
            String base64Key = pem
                    .replace(PEM_HEADER, "")
                    .replace(PEM_FOOTER, "")
                    .replaceAll("\\s", "");

            byte[] decodedKey = Base64.getDecoder().decode(base64Key);

            X509EncodedKeySpec keySpec =
                    new X509EncodedKeySpec(decodedKey);

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");

            return keyFactory.generatePublic(keySpec);

        } catch (Exception exception) {
            throw new ClientDomainException(
                    "Invalid RSA public key PEM"
            );
        }
    }

    @Override
    public String encode(PublicKey publicKey) {

        if (publicKey == null) {
            throw new ClientDomainException(
                    "Public key cannot be null"
            );
        }

        if (!publicKey.getAlgorithm().equalsIgnoreCase("RSA")) {
            throw new ClientDomainException(
                    "Only RSA public keys can be encoded by this converter"
            );
        }

        try {
            String base64Key = Base64.getMimeEncoder(64, new byte[]{'\n'})
                    .encodeToString(publicKey.getEncoded());

            return PEM_HEADER + "\n"
                    + base64Key + "\n"
                    + PEM_FOOTER;

        } catch (Exception exception) {
            throw new ClientDomainException(
                    "Unable to encode RSA public key"
            );
        }
    }
}