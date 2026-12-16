package com.example.IAM_SERVER.Clients.Domain.Model;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidOauthScopeException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class OauthScopeTest {

    // --------------------------------------------------
    // CREATE
    // --------------------------------------------------

    @Test
    void create_ShouldCreateScope_WhenAllFieldsAreValid() {

        // Arrange
        String code = "openid";
        String description = "OpenID Connect authentication scope";

        // Act
        OauthScope scope = OauthScope.create(code, description);

        // Assert
        assertNotNull(scope);

        assertNotNull(scope.getId());
        assertEquals(code, scope.getCode());
        assertEquals(description, scope.getDescription());
        assertNotNull(scope.getCreatedAt());
    }

    @Test
    void create_ShouldGenerateUniqueIds_WhenCalledMultipleTimes() {

        // Arrange
        String code = "openid";
        String description = "OpenID Connect authentication scope";

        // Act
        OauthScope firstScope = OauthScope.create(code, description);
        OauthScope secondScope = OauthScope.create(code, description);

        // Assert
        assertNotEquals(firstScope.getId(), secondScope.getId());
    }

    @Test
    void create_ShouldThrowException_WhenCodeIsNull() {

        // Arrange
        String description = "OpenID Connect authentication scope";

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.create(null, description)
        );
    }

    @Test
    void create_ShouldThrowException_WhenCodeIsBlank() {

        // Arrange
        String description = "OpenID Connect authentication scope";

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.create("   ", description)
        );
    }

    @Test
    void create_ShouldThrowException_WhenDescriptionIsNull() {

        // Arrange
        String code = "openid";

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.create(code, null)
        );
    }

    @Test
    void create_ShouldThrowException_WhenDescriptionIsBlank() {

        // Arrange
        String code = "openid";

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.create(code, "   ")
        );
    }


    // --------------------------------------------------
    // RECONSTITUTE
    // --------------------------------------------------

    @Test
    void reconstitute_ShouldReconstructScope_WhenAllFieldsAreValid() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "openid";
        String description = "OpenID Connect authentication scope";
        Instant createdAt = Instant.now();

        // Act
        OauthScope scope = OauthScope.reconstitute(
                id,
                code,
                description,
                createdAt
        );

        // Assert
        assertNotNull(scope);

        assertEquals(id, scope.getId());
        assertEquals(code, scope.getCode());
        assertEquals(description, scope.getDescription());
        assertEquals(createdAt, scope.getCreatedAt());
    }

    @Test
    void reconstitute_ShouldThrowException_WhenIdIsNull() {

        // Arrange
        String code = "openid";
        String description = "OpenID Connect authentication scope";
        Instant createdAt = Instant.now();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.reconstitute(
                        null,
                        code,
                        description,
                        createdAt
                )
        );
    }

    @Test
    void reconstitute_ShouldThrowException_WhenCreatedAtIsNull() {

        // Arrange
        UUID id = UUID.randomUUID();
        String code = "openid";
        String description = "OpenID Connect authentication scope";

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> OauthScope.reconstitute(
                        id,
                        code,
                        description,
                        null
                )
        );
    }


    // --------------------------------------------------
    // SET CODE
    // --------------------------------------------------

    @Test
    void setCode_ShouldUpdateCode_WhenNewCodeIsValid() {

        // Arrange
        OauthScope scope = createValidScope();
        String newCode = "profile";

        // Act
        scope.setCode(newCode);

        // Assert
        assertEquals(newCode, scope.getCode());
    }

    @Test
    void setCode_ShouldThrowException_WhenCodeIsNull() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode(null)
        );

        assertEquals(originalCode, scope.getCode());
    }

    @Test
    void setCode_ShouldThrowException_WhenCodeIsEmpty() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode("")
        );

        assertEquals(originalCode, scope.getCode());
    }

    @Test
    void setCode_ShouldThrowException_WhenCodeIsBlank() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode("   ")
        );

        assertEquals(originalCode, scope.getCode());
    }

    @Test
    void setCode_ShouldThrowException_WhenCodeContainsLeadingWhitespace() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode(" profile")
        );

        assertEquals(originalCode, scope.getCode());
    }

    @Test
    void setCode_ShouldThrowException_WhenCodeContainsTrailingWhitespace() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode("profile ")
        );

        assertEquals(originalCode, scope.getCode());
    }

    @Test
    void setCode_ShouldAcceptCode_WhenLengthIsExactly100Characters() {

        // Arrange
        OauthScope scope = createValidScope();
        String newCode = "A".repeat(100);

        // Act
        scope.setCode(newCode);

        // Assert
        assertEquals(newCode, scope.getCode());
        assertEquals(100, scope.getCode().length());
    }

    @Test
    void setCode_ShouldThrowException_WhenLengthExceeds100Characters() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalCode = scope.getCode();
        String newCode = "A".repeat(101);

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setCode(newCode)
        );

        assertEquals(originalCode, scope.getCode());
    }


    // --------------------------------------------------
    // SET DESCRIPTION
    // --------------------------------------------------

    @Test
    void setDescription_ShouldUpdateDescription_WhenNewDescriptionIsValid() {

        // Arrange
        OauthScope scope = createValidScope();
        String newDescription = "User profile information";

        // Act
        scope.setDescription(newDescription);

        // Assert
        assertEquals(newDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldThrowException_WhenDescriptionIsNull() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription(null)
        );

        assertEquals(originalDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldThrowException_WhenDescriptionIsEmpty() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription("")
        );

        assertEquals(originalDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldThrowException_WhenDescriptionIsBlank() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription("   ")
        );

        assertEquals(originalDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldThrowException_WhenDescriptionContainsLeadingWhitespace() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription(" User profile information")
        );

        assertEquals(originalDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldThrowException_WhenDescriptionContainsTrailingWhitespace() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription("User profile information ")
        );

        assertEquals(originalDescription, scope.getDescription());
    }

    @Test
    void setDescription_ShouldAcceptDescription_WhenLengthIsExactly255Characters() {

        // Arrange
        OauthScope scope = createValidScope();
        String newDescription = "A".repeat(255);

        // Act
        scope.setDescription(newDescription);

        // Assert
        assertEquals(newDescription, scope.getDescription());
        assertEquals(255, scope.getDescription().length());
    }

    @Test
    void setDescription_ShouldThrowException_WhenLengthExceeds255Characters() {

        // Arrange
        OauthScope scope = createValidScope();
        String originalDescription = scope.getDescription();
        String newDescription = "A".repeat(256);

        // Act & Assert
        assertThrows(
                InvalidOauthScopeException.class,
                () -> scope.setDescription(newDescription)
        );

        assertEquals(originalDescription, scope.getDescription());
    }


    // --------------------------------------------------
    // HELPER
    // --------------------------------------------------

    private static OauthScope createValidScope() {

        return OauthScope.create(
                "openid",
                "OpenID Connect authentication scope"
        );
    }
}