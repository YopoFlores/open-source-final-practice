package com.apuwinery.platform.u202412124.winery.domain.model.valueobjects;

/**
 * Ripening status of a wine batch. It is never persisted; it is calculated at runtime by the aggregate.
 *
 * @author Juan Diego Flores Rios
 */
public enum RipeningStatus {
    /** The batch is ready for bottling. */
    READY,
    /** The batch is still fermenting or temporarily blocked by a critical order. */
    FERMENTING
}
