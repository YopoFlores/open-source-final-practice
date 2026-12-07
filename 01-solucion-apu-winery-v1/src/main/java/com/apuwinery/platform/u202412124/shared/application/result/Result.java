package com.apuwinery.platform.u202412124.shared.application.result;

import java.util.function.Function;

/**
 * Represents the outcome of an application operation: either a success with a value or a failure with an error.
 *
 * @param <T> the success value type
 * @param <E> the error type
 * @author Juan Diego Flores Rios
 */
public sealed interface Result<T, E> {

    /**
     * Successful outcome.
     *
     * @param value the produced value
     * @param <T>   the success value type
     * @param <E>   the error type
     */
    record Success<T, E>(T value) implements Result<T, E> { }

    /**
     * Failed outcome.
     *
     * @param error the error
     * @param <T>   the success value type
     * @param <E>   the error type
     */
    record Failure<T, E>(E error) implements Result<T, E> { }

    /**
     * Creates a successful result.
     *
     * @param value the value
     * @param <T>   the success value type
     * @param <E>   the error type
     * @return a success result
     */
    static <T, E> Result<T, E> success(T value) {
        return new Success<>(value);
    }

    /**
     * Creates a failed result.
     *
     * @param error the error
     * @param <T>   the success value type
     * @param <E>   the error type
     * @return a failure result
     */
    static <T, E> Result<T, E> failure(E error) {
        return new Failure<>(error);
    }

    /**
     * Transforms the success value, keeping failures untouched.
     *
     * @param mapper the transformation
     * @param <R>    the new success type
     * @return the mapped result
     */
    default <R> Result<R, E> map(Function<? super T, ? extends R> mapper) {
        return switch (this) {
            case Success<T, E> success -> Result.success(mapper.apply(success.value()));
            case Failure<T, E> failure -> Result.failure(failure.error());
        };
    }

    /**
     * Chains another operation that also returns a result.
     *
     * @param mapper the next operation
     * @param <R>    the new success type
     * @return the chained result
     */
    default <R> Result<R, E> flatMap(Function<? super T, Result<R, E>> mapper) {
        return switch (this) {
            case Success<T, E> success -> mapper.apply(success.value());
            case Failure<T, E> failure -> Result.failure(failure.error());
        };
    }
}
