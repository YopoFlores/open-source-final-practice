package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

/**
 * Value object referencing a wine batch of the winery bounded context by identity.
 *
 * @param value the wine batch identifier
 * @author Juan Diego Flores Rios
 */
public record WineBatchId(Long value) {

    /**
     * Validates the identifier.
     *
     * @throws IllegalArgumentException when the identifier is null or not positive
     */
    public WineBatchId {
        if (value == null || value <= 0)
            throw new IllegalArgumentException("wine-order.wine-batch-id.invalid");
    }
}
