package com.apuwinery.platform.u202412124.winery.domain.model.aggregates;

import com.apuwinery.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.RipeningStatus;
import lombok.Getter;

import java.util.Objects;

/**
 * WineBatch aggregate root.
 *
 * <p>
 * Represents a high-altitude wine micro-lot monitored by the Terroir Shield platform.
 * Its ripening status is calculated at runtime from its fermentation metrics and
 * from the temporary block applied by critical orders.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class WineBatch extends AbstractDomainAggregateRoot<WineBatch> {

    /**
     * Minimum number of estimated bottles.
     */
    public static final int MIN_BOTTLE_ESTIMATE = 50;

    /**
     * Maximum number of estimated bottles.
     */
    public static final int MAX_BOTTLE_ESTIMATE = 1500;

    /**
     * The unique identifier for the wine batch.
     */
    private Long id;

    /**
     * The unique business code of the wine batch.
     */
    private BatchCode batchCode;

    /**
     * The estimated number of bottles, between 50 and 1500.
     */
    private Integer bottleEstimate;

    /**
     * The fermentation metrics of the wine batch.
     */
    private Metrics fermentationMetrics;

    /**
     * The identifier of the last order registered on the wine batch.
     */
    private Long lastOrderId;

    /**
     * Whether the last registered order has CRITICAL priority.
     */
    private boolean lastOrderCritical;

    /**
     * Version used for optimistic locking.
     */
    private Long version;

    /**
     * Constructor for WineBatch.
     *
     * @param batchCode           The batch code.
     * @param bottleEstimate      The estimated number of bottles (50 to 1500).
     * @param fermentationMetrics The fermentation metrics.
     * @throws IllegalArgumentException if a value is missing or the bottle estimate is out of range.
     */
    public WineBatch(BatchCode batchCode, Integer bottleEstimate, Metrics fermentationMetrics) {
        if (batchCode == null) throw new IllegalArgumentException("Batch code is required");
        if (bottleEstimate == null || bottleEstimate < MIN_BOTTLE_ESTIMATE || bottleEstimate > MAX_BOTTLE_ESTIMATE)
            throw new IllegalArgumentException("Bottle estimate must be between 50 and 1500");
        if (fermentationMetrics == null) throw new IllegalArgumentException("Fermentation metrics are required");
        this.batchCode = batchCode;
        this.bottleEstimate = bottleEstimate;
        this.fermentationMetrics = fermentationMetrics;
        this.lastOrderCritical = false;
    }

    /**
     * Reconstitutes an existing wine batch from persistence state.
     *
     * @param id                  The unique identifier.
     * @param batchCode           The batch code.
     * @param bottleEstimate      The estimated number of bottles.
     * @param fermentationMetrics The fermentation metrics.
     * @param lastOrderId         The last registered order identifier, it can be null.
     * @param lastOrderCritical   Whether the last registered order has CRITICAL priority.
     * @param version             The optimistic locking version.
     * @return The reconstituted WineBatch instance.
     */
    public static WineBatch reconstitute(
            Long id,
            BatchCode batchCode,
            Integer bottleEstimate,
            Metrics fermentationMetrics,
            Long lastOrderId,
            boolean lastOrderCritical,
            Long version) {
        var wineBatch = new WineBatch(batchCode, bottleEstimate, fermentationMetrics);
        wineBatch.id = id;
        wineBatch.lastOrderId = lastOrderId;
        wineBatch.lastOrderCritical = lastOrderCritical;
        wineBatch.version = version;
        return wineBatch;
    }

    /**
     * Checks whether the wine batch can be bottled.
     *
     * <p>Returns {@code false} while lastOrderId has an active value and the last order priority is CRITICAL,
     * simulating a temporary saturation caused by a priority dispatch.</p>
     *
     * @return {@code true} when the wine batch is not blocked; otherwise {@code false}
     */
    public boolean isReadyForBottling() {
        return !(this.lastOrderId != null && this.lastOrderCritical);
    }

    /**
     * Calculates the ripening status.
     *
     * @return READY when phLevel is less than or equal to 3.65 and {@link #isReadyForBottling()} is true;
     * otherwise FERMENTING
     */
    public RipeningStatus getRipeningStatus() {
        return this.fermentationMetrics.isWithinBottlingPhLevel() && this.isReadyForBottling()
                ? RipeningStatus.READY
                : RipeningStatus.FERMENTING;
    }

    /**
     * Checks whether an order has already been registered on the wine batch.
     *
     * @param orderId The order identifier.
     * @return {@code true} when the order is the last registered order; otherwise {@code false}
     */
    public boolean hasRegisteredOrder(Long orderId) {
        return Objects.equals(this.lastOrderId, orderId);
    }

    /**
     * Registers a placed order on the wine batch.
     *
     * @param orderId  The order identifier.
     * @param critical Whether the order priority is CRITICAL.
     * @throws IllegalArgumentException if orderId is null.
     */
    public void registerPlacedOrder(Long orderId, boolean critical) {
        if (orderId == null) throw new IllegalArgumentException("Order id is required");
        this.lastOrderId = orderId;
        this.lastOrderCritical = critical;
    }

    /**
     * Gets the batch code value.
     *
     * @return The batch code as a String.
     */
    public String getBatchCodeValue() {
        return this.batchCode.batchCode();
    }

    /**
     * Gets the acidity (pH) level.
     *
     * @return The pH level.
     */
    public Double getPhLevel() {
        return this.fermentationMetrics.phLevel();
    }

    /**
     * Gets the sugar density.
     *
     * @return The sugar density.
     */
    public Double getSugarDensity() {
        return this.fermentationMetrics.sugarDensity();
    }
}
