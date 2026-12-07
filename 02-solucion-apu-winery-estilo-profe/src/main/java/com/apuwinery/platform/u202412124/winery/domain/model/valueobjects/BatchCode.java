package com.apuwinery.platform.u202412124.winery.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the unique business code of a wine batch.
 *
 * @param batchCode The batch code with strict format {@code APU-BATCH-XXXXX}, where XXXXX are five digits.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record BatchCode(String batchCode) {

    private static final String BATCH_CODE_PATTERN = "^APU-BATCH-\\d{5}$";

    /**
     * Compact constructor for {@link BatchCode}.
     *
     * @throws IllegalArgumentException if batchCode is null or does not match the format APU-BATCH-XXXXX.
     */
    public BatchCode {
        if (batchCode == null || !batchCode.matches(BATCH_CODE_PATTERN)) {
            throw new IllegalArgumentException("Batch code must follow the format APU-BATCH-XXXXX");
        }
    }
}
