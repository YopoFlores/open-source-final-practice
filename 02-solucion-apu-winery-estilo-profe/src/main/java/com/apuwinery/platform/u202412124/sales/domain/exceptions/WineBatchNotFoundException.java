package com.apuwinery.platform.u202412124.sales.domain.exceptions;

/**
 * Exception thrown when a wine batch is not found.
 * @summary
 * This exception is thrown when the wine batch referenced by a wine order does not exist.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class WineBatchNotFoundException extends RuntimeException {
    /**
     * Constructor for the exception.
     * @param wineBatchId The identifier of the wine batch that was not found.
     */
    public WineBatchNotFoundException(Long wineBatchId) {
        super(String.format("Wine batch with ID %s not found.", wineBatchId));
    }
}
