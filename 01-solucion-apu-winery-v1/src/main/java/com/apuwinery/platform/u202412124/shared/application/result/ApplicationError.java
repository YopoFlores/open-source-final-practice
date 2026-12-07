package com.apuwinery.platform.u202412124.shared.application.result;

import java.util.Locale;

/**
 * Describes an expected application failure. The {@code code} determines the HTTP status.
 *
 * @param code    machine readable code (e.g. VALIDATION_ERROR, WINE_BATCH_NOT_FOUND)
 * @param message default English message
 * @param details extra details or message key used as argument for localized messages
 * @author Juan Diego Flores Rios
 */
public record ApplicationError(String code, String message, String details) {

    /**
     * Creates a validation error (HTTP 400).
     *
     * @param field  the invalid field
     * @param reason the reason
     * @return the application error
     */
    public static ApplicationError validationError(String field, String reason) {
        return new ApplicationError("VALIDATION_ERROR", "Validation failed for %s".formatted(field), reason);
    }

    /**
     * Creates a not found error (HTTP 404).
     *
     * @param resource   the resource name
     * @param identifier the identifier searched
     * @return the application error
     */
    public static ApplicationError notFound(String resource, String identifier) {
        return new ApplicationError(toCodePrefix(resource) + "_NOT_FOUND",
                "%s with identifier %s was not found".formatted(resource, identifier), identifier);
    }

    /**
     * Creates a conflict error (HTTP 409).
     *
     * @param resource the resource name
     * @param reason   the reason
     * @return the application error
     */
    public static ApplicationError conflict(String resource, String reason) {
        return new ApplicationError(toCodePrefix(resource) + "_CONFLICT",
                "%s conflict: %s".formatted(resource, reason), reason);
    }

    /**
     * Creates a business rule violation error (HTTP 422).
     *
     * @param rule   the violated rule
     * @param reason the reason or message key
     * @return the application error
     */
    public static ApplicationError businessRuleViolation(String rule, String reason) {
        return new ApplicationError("BUSINESS_RULE_VIOLATION",
                "Business rule %s violated".formatted(rule), reason);
    }

    /**
     * Creates an unexpected error (HTTP 500).
     *
     * @param context where the error happened
     * @param reason  the reason
     * @return the application error
     */
    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError("UNEXPECTED_ERROR",
                "Unexpected error in %s".formatted(context), reason);
    }

    private static String toCodePrefix(String resource) {
        return resource.replaceAll("([a-z])([A-Z])", "$1_$2").replace(' ', '_').toUpperCase(Locale.ROOT);
    }
}
