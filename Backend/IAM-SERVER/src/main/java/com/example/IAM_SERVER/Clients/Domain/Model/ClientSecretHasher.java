import com.example.IAM_SERVER.Clients.Domain.Model.SecretHash;

public interface ClientSecretHasher {

    SecretHash hash(String rawSecret);

    boolean matches(String rawSecret, SecretHash storedHash);
}