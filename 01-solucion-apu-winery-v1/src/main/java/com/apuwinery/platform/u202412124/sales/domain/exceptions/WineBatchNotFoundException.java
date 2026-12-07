package com.apuwinery.platform.u202412124.sales.domain.exceptions;

/**
 * Sales domain exception raised when the referenced wine batch does not exist.
 *
 * @author Juan Diego Flores Rios
 */
public class WineBatchNotFoundException extends RuntimeException {

    /**
     * Creates the exception.
     *
     * @param wineBatchId the wine batch identifier
     */
    public WineBatchNotFoundException(Long wineBatchId) {
        super("Wine batch %d was not found".formatted(wineBatchId));
    }
}
