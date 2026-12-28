
# Project Engineering Instructions

## Project
Portable self-hosted Identity and Access Management platform.

## Technology
- Java 21
- Spring Boot
- Maven
- Spring Security
- Spring Data JPA
- PostgreSQL
- Liquibase
- JUnit 5
- Mockito

## Architecture
- Respect existing package structure.
- Follow existing architectural boundaries.
- Prefer clear separation of domain, application and infrastructure responsibilities.
- Keep business invariants inside appropriate domain objects.
- Avoid unnecessary abstractions and premature generalization.
- Do not introduce new architectural patterns without discussing the reason.

## Database
- PostgreSQL is the primary database.
- Liquibase manages schema changes.
- Use UUID identifiers where established by the project.
- Avoid unnecessary cascading.
- Prefer LAZY relationships.
- Never modify an existing migration without explicit approval.

## Java
- Follow existing naming and coding conventions.
- Prefer constructor injection.
- Avoid Lombok in cryptographic and security-critical classes.
- Keep methods focused and understandable.

## Security
- Never expose secrets, private keys, passwords or tokens.
- Never place production secrets in source code.
- Treat authentication, authorization and cryptographic code as security-sensitive.
- Validate untrusted input.
- Do not weaken security controls to make tests pass.
- Explain security implications of proposed changes.

## Testing
- Use JUnit 5 and Mockito.
- Follow Arrange, Act, Assert.
- Prefer meaningful scenario-based tests.
- Avoid unnecessary stubbing.
- Run relevant tests after implementation.
- Report exactly which tests passed and failed.

## Agent Workflow
1. Inspect existing implementation before changing code.
2. Explain the existing design.
3. Identify affected files and dependencies.
4. Propose a concise implementation plan.
5. Wait for approval before major architectural changes.
6. Implement the approved task.
7. Run relevant tests.
8. Review the Git diff.
9. Report changes, test results and remaining risks.

## Restrictions
- Do not rewrite unrelated modules.
- Do not silently change public APIs.
- Do not add dependencies without explaining why.
- Do not delete existing tests to make builds pass.
- Do not commit or push without explicit approval.
