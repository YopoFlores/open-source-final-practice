package com.apuwinery.platform.u202412124.winery.application.commands;

/**
 * Command to create a wine batch.
 *
 * @param batchCode      The batch code. Cannot be null or blank.
 * @param bottleEstimate The estimated number of bottles. Cannot be null.
 * @param phLevel        The acidity (pH) level. Cannot be null.
 * @param sugarDensity   The sugar density. Cannot be null.
 * @author Juan Diego Flores Rios
 */
public record CreateWineBatchCommand(String batchCode, Integer bottleEstimate, Double phLevel, Double sugarDensity) {
    /**
     * Compact constructor for CreateWineBatchCommand.
     *
     * @throws IllegalArgumentException if a value is null or blank.
     */
    public CreateWineBatchCommand {
        if (batchCode == null || batchCode.isBlank()) throw new IllegalArgumentException("Batch code is required");
        if (bottleEstimate == null) throw new IllegalArgumentException("Bottle estimate is required");
        if (phLevel == null) throw new IllegalArgumentException("Ph level is required");
        if (sugarDensity == null) throw new IllegalArgumentException("Sugar density is required");
    }
}
