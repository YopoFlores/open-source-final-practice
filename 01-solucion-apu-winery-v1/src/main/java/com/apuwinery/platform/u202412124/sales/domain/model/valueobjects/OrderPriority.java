package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

import java.util.Arrays;
import java.util.Locale;

/**
 * Priority of a wine order.
 *
 * @author Juan Diego Flores Rios
 */
public enum OrderPriority {
    /** Low priority. */
    LOW,
    /** Medium priority. */
    MEDIUM,
    /** High priority. */
    HIGH,
    /** Critical priority; temporarily blocks the batch for bottling. */
    CRITICAL;

    /**
     * Parses a priority from text, case-insensitive.
     *
     * @param value the text value
     * @return the order priority
     * @throws IllegalArgumentException when the value is not a valid priority
     */
    public static OrderPriority fromString(String value) {
        if (value == null) throw new IllegalArgumentException("wine-order.order-priority.invalid");
        return Arrays.stream(values())
                .filter(priority -> priority.name().equals(value.trim().toUpperCase(Locale.ROOT)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("wine-order.order-priority.invalid"));
    }
}
