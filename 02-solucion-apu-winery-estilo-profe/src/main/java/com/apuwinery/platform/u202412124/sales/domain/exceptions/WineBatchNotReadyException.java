package com.apuwinery.platform.u202412124.sales.domain.exceptions;

/**
 * Exception thrown when a wine batch is not ready to receive orders.
 * @summary
 * This exception is the local translation, in the sales bounded context, of a FERMENTING ripening status.
 * @see RuntimeException
 * @author Juan Diego Flores Rios
 */
public class WineBatchNotReadyException extends RuntimeException {
    /**
     * Constructor for the exception.
     * @param wineBatchId The identifier of the wine batch that is still fermenting.
     */
    public WineBatchNotReadyException(Long wineBatchId) {
        super(String.format("Wine batch with ID %s is still FERMENTING.", wineBatchId));
    }
}
