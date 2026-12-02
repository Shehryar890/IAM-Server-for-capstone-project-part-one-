package com.example.IAM_SERVER.Realm.Adapter.Jpa.Utilities;

import org.hibernate.exception.ConstraintViolationException;

public final class DatabaseExceptionUtils {

    private DatabaseExceptionUtils() {
        // Prevent instantiation
    }

    public static boolean hasConstraintViolation(
            Throwable exception,
            String constraintName
    ) {

        Throwable cause = exception;

        while (cause != null) {

            if (cause instanceof ConstraintViolationException cve) {

                return constraintName.equals(
                        cve.getConstraintName()
                );
            }

            cause = cause.getCause();
        }

        return false;
    }
}