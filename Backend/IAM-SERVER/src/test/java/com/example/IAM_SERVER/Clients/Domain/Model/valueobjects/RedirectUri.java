package com.example.IAM_SERVER.Clients.Domain.Model.valueobjects;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidRedirectUriException;

import java.net.URI;

public record RedirectUri(String value) {

    public RedirectUri {

        if (value == null || value.isBlank()) {
            throw new InvalidRedirectUriException(
                    "Redirect URI cannot be null or blank."
            );
        }

        // Do not silently modify a registered URI.
        if (!value.equals(value.trim())) {
            throw new InvalidRedirectUriException(
                    "Redirect URI cannot contain leading or trailing whitespace."
            );
        }

         URI parsedUri;

        try {
            parsedUri = URI.create(value);
        } catch (IllegalArgumentException exception) {
            throw new InvalidRedirectUriException(
                    "Redirect URI has an invalid URI format."
            );
        }

        // URI must be absolute and contain a scheme.
        if (!parsedUri.isAbsolute() || parsedUri.getScheme() == null) {
            throw new InvalidRedirectUriException(
                    "Redirect URI must be an absolute URI with a scheme."
            );
        }

        // Redirect URI must not contain a fragment.
        if (parsedUri.getFragment() != null) {
            throw new InvalidRedirectUriException(
                    "Redirect URI must not contain a fragment."
            );
        }

        // Redirect URI must not contain user information.
        if (parsedUri.getRawUserInfo() != null) {
            throw new InvalidRedirectUriException(
                    "Redirect URI must not contain user information."
            );
        }

        String scheme = parsedUri.getScheme().toLowerCase();

        // Apply HTTP-specific validations.
        if ("http".equals(scheme) || "https".equals(scheme)) {
            validateHttpUri(parsedUri);
        }
    }

    private static void validateHttpUri(URI uri) {

        // HTTP URI must contain a valid host.
        if (uri.getHost() == null || uri.getHost().isBlank()) {
            throw new InvalidRedirectUriException(
                    "HTTP redirect URI must contain a valid host."
            );
        }

        // -1 means no explicit port was provided.
        // Otherwise, the port must be between 0 and 65535.
        int port = uri.getPort();

        if (port != -1 && (port < 0 || port > 65535)) {
            throw new InvalidRedirectUriException(
                    "Redirect URI contains an invalid port."
            );
        }
    }
}
