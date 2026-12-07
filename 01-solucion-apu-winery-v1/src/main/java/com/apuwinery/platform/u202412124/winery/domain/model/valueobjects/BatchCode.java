package com.apuwinery.platform.u202412124.winery.domain.model.valueobjects;

/**
 * Value object for the unique code of a wine batch, with strict format {@code APU-BATCH-XXXXX}
 * where XXXXX are five digits.
 *
 * @param value the batch code
 * @author Juan Diego Flores Rios
 */
public record BatchCode(String value) {

    private static final String BATCH_CODE_PATTERN = "^APU-BATCH-\\d{5}$";

    /**
     * Validates the batch code format.
     *
     * @throws IllegalArgumentException when the code is null or does not match the format
     */
    public BatchCode {
        if (value == null || !value.matches(BATCH_CODE_PATTERN))
            throw new IllegalArgumentException("wine-batch.batch-code.invalid");
    }
}
