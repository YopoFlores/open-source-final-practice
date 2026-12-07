package com.apuwinery.platform.u202412124.sales.domain.model.aggregates;

import com.apuwinery.platform.u202412124.sales.domain.model.events.OrderPlacedEvent;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * WineOrder aggregate root.
 *
 * <p>
 * Represents the priority allocation of wine bottles of a wine batch to a high-end restaurant.
 * </p>
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class WineOrder extends AbstractDomainAggregateRoot<WineOrder> {
    /**
     * The unique identifier for the wine order.
     */
    private Long id;

    /**
     * The identifier of the wine batch of the order.
     */
    private WineBatchId wineBatchId;

    /**
     * The sommelier tasting and reservation validation notes.
     */
    private SommelierNotes sommelierNotes;

    /**
     * The order priority.
     */
    private OrderPriority orderPriority;

    /**
     * The order date and time.
     */
    private LocalDateTime orderedAt;

    /**
     * Default constructor used for reconstitution.
     */
    private WineOrder() {
    }

    /**
     * Constructor for WineOrder.
     *
     * @param wineBatchId    The wine batch identifier.
     * @param sommelierNotes The sommelier notes.
     * @param orderPriority  The order priority.
     * @param orderedAt      The order date and time. Cannot be later than the current date and time.
     * @throws IllegalArgumentException if a value is missing or orderedAt is in the future.
     */
    public WineOrder(Long wineBatchId, String sommelierNotes, OrderPriority orderPriority, LocalDateTime orderedAt) {
        if (orderPriority == null) throw new IllegalArgumentException("Order priority is required");
        if (orderedAt == null) throw new IllegalArgumentException("Ordered at is required");
        if (orderedAt.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("Ordered at cannot be later than the current date and time");
        this.wineBatchId = new WineBatchId(wineBatchId);
        this.sommelierNotes = new SommelierNotes(sommelierNotes);
        this.orderPriority = orderPriority;
        this.orderedAt = orderedAt;
    }

    /**
     * Reconstitutes an existing wine order from persistence state.
     *
     * @param id             The unique identifier.
     * @param wineBatchId    The wine batch identifier.
     * @param sommelierNotes The sommelier notes.
     * @param orderPriority  The order priority.
     * @param orderedAt      The order date and time.
     * @return The reconstituted WineOrder instance.
     */
    public static WineOrder reconstitute(
            Long id,
            WineBatchId wineBatchId,
            SommelierNotes sommelierNotes,
            OrderPriority orderPriority,
            LocalDateTime orderedAt) {
        var wineOrder = new WineOrder();
        wineOrder.id = id;
        wineOrder.wineBatchId = wineBatchId;
        wineOrder.sommelierNotes = sommelierNotes;
        wineOrder.orderPriority = orderPriority;
        wineOrder.orderedAt = orderedAt;
        return wineOrder;
    }

    /**
     * Registers an {@link OrderPlacedEvent} so the infrastructure can publish it
     * once the wine order has been persisted and carries its identifier.
     */
    public void onPlaced() {
        registerDomainEvent(OrderPlacedEvent.from(this));
    }

    /**
     * Gets the wine batch identifier value.
     *
     * @return The wine batch identifier as a Long.
     */
    public Long getWineBatchIdValue() {
        return this.wineBatchId.wineBatchId();
    }

    /**
     * Gets the sommelier notes value.
     *
     * @return The sommelier notes as a String.
     */
    public String getSommelierNotesValue() {
        return this.sommelierNotes.sommelierNotes();
    }
}
