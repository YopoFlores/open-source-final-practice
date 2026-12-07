package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing a wine batch identifier.
 *
 * <p>
 * It allows the {@code WineOrder} aggregate to reference a wine batch of the {@code winery}
 * bounded context strictly by identity.
 * </p>
 *
 * @param wineBatchId The wine batch identifier. Cannot be null or less than 1.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record WineBatchId(Long wineBatchId) {

    /**
     * Compact constructor for {@link WineBatchId}.
     *
     * @throws IllegalArgumentException if {@code wineBatchId} is null or less than 1.
     */
    public WineBatchId {
        if (wineBatchId == null || wineBatchId < 1) {
            throw new IllegalArgumentException("Wine batch id cannot be null or less than 1");
        }
    }
}
