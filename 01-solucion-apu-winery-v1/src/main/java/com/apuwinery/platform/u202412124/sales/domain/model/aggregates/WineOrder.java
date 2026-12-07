package com.apuwinery.platform.u202412124.sales.domain.model.aggregates;

import com.apuwinery.platform.u202412124.sales.domain.model.events.OrderPlacedEvent;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * WineOrder aggregate root of the sales bounded context.
 * Represents the priority allocation of wine bottles of a batch to a high-end restaurant.
 *
 * @author Juan Diego Flores Rios
 */
@Getter
public class WineOrder extends AbstractDomainAggregateRoot<WineOrder> {

    private Long id;
    private WineBatchId wineBatchId;
    private SommelierNotes sommelierNotes;
    private OrderPriority orderPriority;
    private LocalDateTime orderedAt;

    /**
     * Creates a new wine order.
     *
     * @param wineBatchId    the referenced wine batch
     * @param sommelierNotes the sommelier notes
     * @param orderPriority  the order priority
     * @param orderedAt      the order date and time, not after the current server date and time
     * @throws IllegalArgumentException when a business rule is violated
     */
    public WineOrder(WineBatchId wineBatchId, SommelierNotes sommelierNotes, OrderPriority orderPriority,
                     LocalDateTime orderedAt) {
        if (wineBatchId == null) throw new IllegalArgumentException("wine-order.wine-batch-id.invalid");
        if (sommelierNotes == null) throw new IllegalArgumentException("wine-order.sommelier-notes.invalid");
        if (orderPriority == null) throw new IllegalArgumentException("wine-order.order-priority.invalid");
        if (orderedAt == null) throw new IllegalArgumentException("wine-order.ordered-at.required");
        if (orderedAt.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("wine-order.ordered-at.future");
        this.wineBatchId = wineBatchId;
        this.sommelierNotes = sommelierNotes;
        this.orderPriority = orderPriority;
        this.orderedAt = orderedAt;
    }

    /**
     * Rebuilds a wine order from persisted state (no future date validation is applied again).
     *
     * @param id             the identifier
     * @param wineBatchId    the wine batch
     * @param sommelierNotes the notes
     * @param orderPriority  the priority
     * @param orderedAt      the order date and time
     * @return the reconstituted aggregate
     */
    public static WineOrder reconstitute(Long id, WineBatchId wineBatchId, SommelierNotes sommelierNotes,
                                         OrderPriority orderPriority, LocalDateTime orderedAt) {
        var wineOrder = new WineOrder();
        wineOrder.id = id;
        wineOrder.wineBatchId = wineBatchId;
        wineOrder.sommelierNotes = sommelierNotes;
        wineOrder.orderPriority = orderPriority;
        wineOrder.orderedAt = orderedAt;
        return wineOrder;
    }

    private WineOrder() { }

    /**
     * Marks the order as placed, registering the distributed {@link OrderPlacedEvent}.
     * It must be called once the order has an identifier.
     */
    public void place() {
        if (id == null) throw new IllegalStateException("wine-order.not-persisted");
        registerDomainEvent(new OrderPlacedEvent(wineBatchId.value(), id, orderPriority, orderedAt));
    }
}
