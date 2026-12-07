package com.apuwinery.platform.u202412124.shared.domain.model.valueobjects;

/**
 * Value object holding the chemical fermentation metrics of a wine batch.
 *
 * @param phLevel      the acidity (pH) level, between 0 and 14
 * @param sugarDensity the sugar density, zero or positive
 * @author Juan Diego Flores Rios
 */
public record Metrics(Double phLevel, Double sugarDensity) {

    /** Maximum acidity level allowed for a batch to be considered ready for bottling. */
    public static final double READY_PH_THRESHOLD = 3.65;

    /**
     * Validates the metrics.
     *
     * @throws IllegalArgumentException when a value is missing or out of range
     */
    public Metrics {
        if (phLevel == null || phLevel < 0 || phLevel > 14)
            throw new IllegalArgumentException("metrics.ph-level.invalid");
        if (sugarDensity == null || sugarDensity < 0)
            throw new IllegalArgumentException("metrics.sugar-density.invalid");
    }

    /**
     * Checks whether the acidity is within the bottling threshold (pH less than or equal to 3.65).
     *
     * @return true when phLevel is less than or equal to the threshold
     */
    public boolean isWithinBottlingAcidity() {
        return phLevel <= READY_PH_THRESHOLD;
    }
}
