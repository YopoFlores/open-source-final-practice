package com.apuwinery.platform.u202412124.shared.interfaces.rest;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler that translates exceptions into localized problem detail responses.
 *
 * @author Juan Diego Flores Rios
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles domain validation errors raised by value objects and aggregates (HTTP 400).
     *
     * @param exception the exception whose message is a message key
     * @return the problem detail response
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException exception) {
        var error = ApplicationError.validationError("request", exception.getMessage());
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }

    /**
     * Handles malformed JSON bodies (HTTP 400).
     *
     * @param exception the exception
     * @return the problem detail response
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleNotReadable(HttpMessageNotReadableException exception) {
        var error = ApplicationError.validationError("request-body", "validation.request.malformed");
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }

    /**
     * Handles concurrent modification conflicts detected by optimistic locking (HTTP 409).
     *
     * @param exception the exception
     * @return the problem detail response
     */
    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ProblemDetail> handleOptimisticLocking(ObjectOptimisticLockingFailureException exception) {
        var error = ApplicationError.conflict("WineBatch", "wine-batch.concurrent-modification");
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }

    /**
     * Handles any other unexpected exception (HTTP 500).
     *
     * @param exception the exception
     * @return the problem detail response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleException(Exception exception) {
        var error = ApplicationError.unexpected("global-exception-handler", exception.getMessage());
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }
}
