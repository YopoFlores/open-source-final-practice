package com.apuwinery.platform.u202412124.sales.domain.exceptions;

/**
 * Sales domain exception raised when the referenced wine batch is still FERMENTING,
 * so an order cannot be placed on it. It is the local translation of the winery ripening status.
 *
 * @author Juan Diego Flores Rios
 */
public class WineBatchNotReadyException extends RuntimeException {

    /**
     * Creates the exception.
     *
     * @param wineBatchId the wine batch identifier
     */
    public WineBatchNotReadyException(Long wineBatchId) {
        super("Wine batch %d is still fermenting".formatted(wineBatchId));
    }
}
