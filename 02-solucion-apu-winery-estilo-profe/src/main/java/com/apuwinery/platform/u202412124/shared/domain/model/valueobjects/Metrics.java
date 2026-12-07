package com.apuwinery.platform.u202412124.shared.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the chemical fermentation metrics of a wine batch.
 *
 * <p>
 * It is immutable and shared between bounded contexts. It knows whether the acidity level
 * is within the threshold required for bottling.
 * </p>
 *
 * @param phLevel      The acidity (pH) level. Cannot be null and must be between 0 and 14.
 * @param sugarDensity The sugar density. Cannot be null or less than 0.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record Metrics(Double phLevel, Double sugarDensity) {

    /**
     * Maximum acidity (pH) level allowed for a wine batch to be bottled.
     */
    public static final double BOTTLING_PH_LEVEL_THRESHOLD = 3.65;

    /**
     * Compact constructor for {@link Metrics}.
     *
     * @throws IllegalArgumentException if phLevel is null or out of range, or sugarDensity is null or negative.
     */
    public Metrics {
        if (phLevel == null || phLevel < 0 || phLevel > 14) {
            throw new IllegalArgumentException("Ph level cannot be null and must be between 0 and 14");
        }
        if (sugarDensity == null || sugarDensity < 0) {
            throw new IllegalArgumentException("Sugar density cannot be null or less than 0");
        }
    }

    /**
     * Checks whether the acidity level is less than or equal to the bottling threshold (3.65).
     *
     * @return {@code true} when phLevel is less than or equal to 3.65; otherwise {@code false}
     */
    public boolean isWithinBottlingPhLevel() {
        return phLevel <= BOTTLING_PH_LEVEL_THRESHOLD;
    }
}
