package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

/**
 * Priority of a wine order.
 *
 * @author Juan Diego Flores Rios
 */
public enum OrderPriority {
    /**
     * Low priority.
     */
    LOW,
    /**
     * Medium priority.
     */
    MEDIUM,
    /**
     * High priority.
     */
    HIGH,
    /**
     * Critical priority. It temporarily blocks the wine batch for bottling.
     */
    CRITICAL
}
