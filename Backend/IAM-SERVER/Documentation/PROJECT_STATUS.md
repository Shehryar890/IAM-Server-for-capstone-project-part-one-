# IAM Server: What Has Been Built

This document describes the backend that currently exists in this repository. It is an implementation inventory, not a roadmap or production-readiness claim.

## Purpose

IAM Server is a self-hosted identity and access-management backend. The implemented foundation supports platform-administrator authentication, realm and client registration, JWT access tokens, refresh-token rotation, and protected server signing keys.

## Technology and runtime

- Java 21, Spring Boot, Maven
- Spring MVC, Spring Security, Spring Data JPA
- PostgreSQL with Liquibase-managed schema migrations
- Nimbus JOSE + JWT for RS256 JWTs
- Picocli for administrator bootstrap commands
- OpenAPI UI, Actuator, and Prometheus dependencies are included

The HTTP server defaults to port `9000`. The active Spring profiles in `application.yaml` are `dev,dev-no-security`; that is a development-oriented default and should be changed deliberately for a protected deployment.

## Implemented architecture

The project generally follows a ports-and-adapters structure:

```text
HTTP controller or CLI command
        -> application use case/service
        -> domain model and validation
        -> outbound port
        -> JPA/security/crypto adapter
```

The principal modules are:

| Module | What is implemented |
| --- | --- |
| `platformAdmin` | Bootstrap registration use case, username/password login, password hashing, JPA persistence, JWT and refresh-token issuance, and a CLI hierarchy for creating an initial administrator. |
| `Realm` | Realm domain model, validation, duplicate-key protection, transactional registration, JPA adapter, REST creation endpoint, and logging aspect. |
| `Clients` | Client domain model, client creation workflow, redirect-URI and OAuth-scope associations, private-client authentication configuration, JPA adapters, and tests. |
| `Keys` | Server RSA signing-key creation/loading, encrypted private-key persistence, JWT signing/verification, refresh-token generation/rotation/revocation, and secure cookie configuration. |
| `Security` | Stateless Spring Security filter chains, a platform-admin authentication provider/filter, and an authentication entry point. |
| `GlobalErrorHandling` | Structured error response format and handlers for application, validation, malformed-body, framework, and unexpected errors. |
| `Logging` | Per-request correlation ID placed in MDC and returned as `X-Request-ID`. |

## Public HTTP routes currently present

All routes are versioned under `/api/v1`.

| Method and route | Behavior | Request / response notes |
| --- | --- | --- |
| `POST /admin/login` | Authenticates a platform administrator. | Requires `username` and `password`. On success returns `200` with HttpOnly access and refresh-token cookies and no response body. The response includes `Cache-Control: no-store` and `Pragma: no-cache`. |
| `POST /auth/refresh` | Rotates a refresh token and issues new access and refresh cookies. | Reads the configured refresh-token cookie. Returns `200` with replacement cookies. |
| `POST /auth/logout` | Revokes the submitted refresh-token family and clears both auth cookies. | Logout remains successful if the token is missing or unknown; returns `204`. |
| `POST /realms` | Creates a realm. | Requires a name and realm key; optional description. Returns `201` and the created realm. |
| `POST /clients` | Creates a client in an enabled realm. | Accepts realm, client, redirect URI, scope, and optional private-client authentication data. Returns `201` and the created client. |

Swagger/OpenAPI paths are permitted by the production security configuration (`/swagger-ui/**` and `/v3/api-docs/**`). This document only lists controller routes found in source; it does not replace the generated OpenAPI contract.

## Authentication and token flow

1. An administrator is created through the CLI command hierarchy: `iamcli iam admin create`.
2. The login endpoint checks the submitted password against the stored password hash.
3. A successful login creates a 15-minute RS256 access token and a persisted refresh token, then returns each as an HttpOnly cookie.
4. `POST /auth/refresh` validates the refresh token, creates a new access token, and rotates the refresh token transactionally.
5. `POST /auth/logout` revokes every refresh token in the same family and expires the cookies.

The cookie names, paths, `HttpOnly`, `SameSite`, and `Secure` settings come from `iam.cookies`. Development configuration sets `secure: false`; HTTPS deployments must set it to `true`.

## Signing-key protection at startup

The server maintains an active RSA signing key for JWTs. At startup it loads an existing key from the database or generates one if none exists.

- The master encryption key is loaded from a PKCS#12 Java KeyStore.
- A generated AES data-encryption key encrypts the RSA private key.
- The master key wraps the data-encryption key before persistence.
- The public key, encrypted private key, wrapped data-encryption key, status, timestamps, algorithm, and key ID are persisted in `signing_key`.

See [StartupFile.md](StartupFile.md) for the detailed key-management design and diagrams.

## Persistence model

Liquibase is configured from `src/main/resources/db/changelog/db.changelog-master.yaml`. The current migration set includes schema for:

- platform administrators and platform-admin refresh tokens
- server signing keys and an updated-at trigger
- realms
- clients, redirect URIs, scopes, and permissions
- private-client authentication methods and configurations
- client public-key authentication, supported algorithms, TLS methods, and trusted certificates

Existing migrations are part of the database history and should be treated as immutable. Add a new migration for a schema change.

## Local setup prerequisites

The application expects these database environment variables:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

It also needs an existing PKCS#12 key store containing the master AES key. The default development locations are:

```text
C:/iam-dev/keystore/keystore.p12
C:/iam-dev/secrets/keystore.password
```

These may be overridden with `IAM_KEYSTORE_PATH`, `IAM_KEYSTORE_TYPE`, `IAM_KEYSTORE_ALIAS`, and `IAM_KEYSTORE_PASSWORD_PATH`. Do not store the key store, password file, private keys, passwords, or tokens in source control.

From the project directory, run the server with:

```powershell
.\mvnw.cmd spring-boot:run
```

To create the first platform administrator, use the interactive CLI from a terminal with access to the same configured database and key-store settings:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=iamcli iam admin create"
```

## Quality evidence available today

`mvnw.cmd test` was run against this working tree. The build completed successfully with **309 tests run, 0 failures, 0 errors, and 0 skipped**.

Test coverage is strongest in the client module: client creation, domain validation, authentication-method factories, RSA public-key validation/conversion, secret hashing, JPA adapters, and mappers. A successful unit test run does not establish an end-to-end deployment: PostgreSQL/Liquibase startup, real key-store access, security filter behavior, and HTTP routes still need environment-level verification.

## Known implementation boundary

The repository currently contains creation and authentication flows, but not a complete IAM management API. In particular, this inventory did not find REST controllers for listing/updating/deleting realms or clients, OAuth token-exchange endpoints, user/identity lifecycle management, role/permission administration APIs, a public JWKS endpoint, or signing-key rotation endpoints. Treat those as unimplemented HTTP capabilities unless they are introduced elsewhere.

## Useful source locations

- Application entry point: `src/main/java/com/example/IAM_SERVER/IamServerApplication.java`
- HTTP controllers: `Clients/.../CreateClientController.java`, `Realm/.../CreateRealmController.java`, `platformAdmin/.../PlatformAdminLoginController.java`, and `Keys/adapters/in`
- Security configuration: `src/main/java/com/example/IAM_SERVER/Security/PlatformAdmin`
- Database master changelog: `src/main/resources/db/changelog/db.changelog-master.yaml`
- Runtime configuration: `src/main/resources/application.yaml`
- Key-management design: `Documentation/StartupFile.md`
