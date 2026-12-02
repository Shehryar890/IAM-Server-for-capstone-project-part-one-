
import java.security.PublicKey;

public interface ClientPublicKeyPemConverter {

    PublicKey decode(String pem);

    String encode(PublicKey publicKey);
}