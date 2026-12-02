
package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public class InvalidCertificateFingerprintException extends RuntimeException {

    public InvalidCertificateFingerprintException(String message) {
        super(message);
    }
}