package com.apuwinery.platform.u202412124.shared.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Assembler that converts an {@link ApplicationError} into an RFC 9457 {@link ProblemDetail} response,
 * localized according to the current request locale.
 *
 * @author Juan Diego Flores Rios
 */
public final class ProblemDetailFromApplicationErrorAssembler {

    private static final String BUNDLE_NAME = "messages";

    private ProblemDetailFromApplicationErrorAssembler() { }

    /**
     * Converts an application error into a response entity with a problem detail body.
     *
     * @param error the application error
     * @return the response entity
     */
    public static ResponseEntity<ProblemDetail> toResponseFromApplicationError(ApplicationError error) {
        var status = toStatusFromErrorCode(error.code());
        var problemDetail = ProblemDetail.forStatusAndDetail(status, toLocalizedMessage(error));
        problemDetail.setTitle(status instanceof HttpStatus httpStatus ? httpStatus.getReasonPhrase() : "Error");
        problemDetail.setProperty("code", error.code());
        return ResponseEntity.status(status).body(problemDetail);
    }

    /**
     * Maps an error code to an HTTP status.
     *
     * @param code the error code
     * @return the HTTP status
     */
    public static HttpStatusCode toStatusFromErrorCode(String code) {
        return switch (code) {
            case "VALIDATION_ERROR" -> HttpStatus.BAD_REQUEST;
            case "BUSINESS_RULE_VIOLATION" -> HttpStatus.valueOf(422);
            case String value when value.endsWith("_NOT_FOUND") -> HttpStatus.NOT_FOUND;
            case String value when value.endsWith("_CONFLICT") -> HttpStatus.CONFLICT;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }

    /**
     * Resolves a message key with the current locale, returning the key itself when not found.
     *
     * @param keyOrText a message key or a plain text
     * @return the localized text
     */
    public static String localize(String keyOrText) {
        if (keyOrText == null) return "";
        try {
            var bundle = ResourceBundle.getBundle(BUNDLE_NAME, LocaleContextHolder.getLocale(),
                    ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES));
            return bundle.containsKey(keyOrText) ? bundle.getString(keyOrText) : keyOrText;
        } catch (MissingResourceException exception) {
            return keyOrText;
        }
    }

    private static String toLocalizedMessage(ApplicationError error) {
        var specificKey = "error.%s.message".formatted(error.code().toLowerCase(Locale.ROOT).replace('_', '-'));
        var template = localize(specificKey);
        if (template.equals(specificKey)) return error.message();
        return MessageFormat.format(template, localize(error.details()));
    }
}
