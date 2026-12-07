package com.apuwinery.platform.u202412124.sales.domain.model.events;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Domain event published when a new {@link WineOrder} is successfully placed and persisted.
 *
 * @param wineBatchId   The identifier of the wine batch of the order.
 * @param orderId       The identity assigned to the newly placed order.
 * @param orderPriority The order priority.
 * @param orderedAt     The order date and time.
 * @author Juan Diego Flores Rios
 */
public record OrderPlacedEvent(
        Long wineBatchId,
        Long orderId,
        OrderPriority orderPriority,
        LocalDateTime orderedAt) {

    /**
     * Convenience factory that extracts all needed fields from a saved {@link WineOrder}.
     *
     * @param wineOrder the saved wine order (must already carry a non-null id)
     * @return a fully populated {@link OrderPlacedEvent}
     */
    public static OrderPlacedEvent from(WineOrder wineOrder) {
        return new OrderPlacedEvent(
                wineOrder.getWineBatchIdValue(),
                wineOrder.getId(),
                wineOrder.getOrderPriority(),
                wineOrder.getOrderedAt());
    }
}
