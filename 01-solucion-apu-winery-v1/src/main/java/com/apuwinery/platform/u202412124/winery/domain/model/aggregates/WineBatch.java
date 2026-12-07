package com.apuwinery.platform.u202412124.winery.domain.model.aggregates;

import com.apuwinery.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.RipeningStatus;
import lombok.Getter;

import java.util.Objects;

/**
 * WineBatch aggregate root of the winery bounded context.
 * <p>
 * Holds the fermentation metrics of a high-altitude micro-lot and calculates its ripening status at runtime.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class WineBatch extends AbstractDomainAggregateRoot<WineBatch> {

    /** Minimum bottle estimate allowed. */
    public static final int MIN_BOTTLE_ESTIMATE = 50;

    /** Maximum bottle estimate allowed. */
    public static final int MAX_BOTTLE_ESTIMATE = 1500;

    private Long id;
    private BatchCode batchCode;
    private Integer bottleEstimate;
    private Metrics fermentationMetrics;
    private Long lastOrderId;
    private boolean criticalDispatchActive;
    private Long version;

    /**
     * Creates a new wine batch.
     *
     * @param batchCode           the unique batch code
     * @param bottleEstimate      the estimated number of bottles (50 to 1500)
     * @param fermentationMetrics the fermentation metrics
     * @throws IllegalArgumentException when a business rule is violated
     */
    public WineBatch(BatchCode batchCode, Integer bottleEstimate, Metrics fermentationMetrics) {
        if (batchCode == null) throw new IllegalArgumentException("wine-batch.batch-code.invalid");
        if (bottleEstimate == null || bottleEstimate < MIN_BOTTLE_ESTIMATE || bottleEstimate > MAX_BOTTLE_ESTIMATE)
            throw new IllegalArgumentException("wine-batch.bottle-estimate.out-of-range");
        if (fermentationMetrics == null) throw new IllegalArgumentException("wine-batch.metrics.required");
        this.batchCode = batchCode;
        this.bottleEstimate = bottleEstimate;
        this.fermentationMetrics = fermentationMetrics;
        this.lastOrderId = null;
        this.criticalDispatchActive = false;
    }

    /**
     * Rebuilds a wine batch from persisted state.
     *
     * @param id                     the identifier
     * @param batchCode              the batch code
     * @param bottleEstimate         the bottle estimate
     * @param fermentationMetrics    the fermentation metrics
     * @param lastOrderId            the last order identifier, nullable
     * @param criticalDispatchActive whether the last order was CRITICAL
     * @param version                the optimistic locking version
     * @return the reconstituted aggregate
     */
    public static WineBatch reconstitute(Long id, BatchCode batchCode, Integer bottleEstimate,
                                         Metrics fermentationMetrics, Long lastOrderId,
                                         boolean criticalDispatchActive, Long version) {
        var wineBatch = new WineBatch(batchCode, bottleEstimate, fermentationMetrics);
        wineBatch.id = id;
        wineBatch.lastOrderId = lastOrderId;
        wineBatch.criticalDispatchActive = criticalDispatchActive;
        wineBatch.version = version;
        return wineBatch;
    }

    /**
     * Checks whether the batch can be bottled. It returns false while there is an active
     * last order whose priority was CRITICAL (temporary saturation by priority dispatch).
     *
     * @return true when the batch is not blocked by a critical order
     */
    public boolean isReadyForBottling() {
        return !(lastOrderId != null && criticalDispatchActive);
    }

    /**
     * Calculates the ripening status: READY when phLevel is less than or equal to 3.65
     * and {@link #isReadyForBottling()} is true; FERMENTING otherwise.
     *
     * @return the calculated ripening status
     */
    public RipeningStatus getRipeningStatus() {
        return fermentationMetrics.isWithinBottlingAcidity() && isReadyForBottling()
                ? RipeningStatus.READY
                : RipeningStatus.FERMENTING;
    }

    /**
     * Checks whether the given order has already been registered on this batch (idempotency).
     *
     * @param orderId the order identifier
     * @return true when the order is the last registered order
     */
    public boolean hasRegisteredOrder(Long orderId) {
        return Objects.equals(lastOrderId, orderId);
    }

    /**
     * Registers a placed order on the batch, updating {@code lastOrderId}.
     *
     * @param orderId  the order identifier
     * @param critical whether the order priority is CRITICAL
     */
    public void registerOrderPlacement(Long orderId, boolean critical) {
        if (orderId == null) throw new IllegalArgumentException("wine-batch.order-id.required");
        this.lastOrderId = orderId;
        this.criticalDispatchActive = critical;
    }
}
