package com.apuwinery.platform.u202412124.shared.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.function.Function;

/**
 * Assembler that converts an application {@link Result} into an HTTP response.
 *
 * @author Juan Diego Flores Rios
 */
public final class ResponseEntityAssembler {

    private ResponseEntityAssembler() { }

    /**
     * Converts a result into a response entity: the success value is mapped to a resource,
     * the failure is mapped to a localized problem detail.
     *
     * @param result                   the application result
     * @param successResourceAssembler the success value to resource mapper
     * @param successStatus            the HTTP status for success
     * @param <T>                      the success value type
     * @param <R>                      the resource type
     * @return the response entity
     */
    public static <T, R> ResponseEntity<?> toResponseEntityFromResult(
            Result<T, ApplicationError> result,
            Function<? super T, R> successResourceAssembler,
            HttpStatusCode successStatus) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    new ResponseEntity<>(successResourceAssembler.apply(success.value()), successStatus);
            case Result.Failure<T, ApplicationError> failure ->
                    ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(failure.error());
        };
    }
}
