package com.apuwinery.platform.u202412124.winery.domain.model.valueobjects;

/**
 * Ripening status of a wine batch.
 *
 * <p>It is never persisted; it is calculated at runtime by the {@code WineBatch} aggregate.</p>
 *
 * @author Juan Diego Flores Rios
 */
public enum RipeningStatus {
    /**
     * The wine batch is ready for bottling.
     */
    READY,
    /**
     * The wine batch is still fermenting or temporarily blocked by a critical order.
     */
    FERMENTING
}
