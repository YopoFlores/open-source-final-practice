package com.apuwinery.platform.u202412124.sales.interfaces.events;

import java.time.LocalDateTime;

/**
 * Integration event published by the {@code sales} bounded context when a new wine order
 * has been successfully placed and persisted.
 *
 * <p>This is the <em>published language</em> of the {@code sales} context. Other bounded contexts
 * (e.g. {@code winery}) must listen to this event rather than to the internal domain event
 * {@link com.apuwinery.platform.u202412124.sales.domain.model.events.OrderPlacedEvent}.</p>
 *
 * @param wineBatchId   The identifier of the wine batch of the order.
 * @param orderId       The identity assigned to the newly placed order.
 * @param orderPriority The order priority name (LOW, MEDIUM, HIGH or CRITICAL).
 * @param orderedAt     The order date and time.
 * @author Juan Diego Flores Rios
 */
public record OrderPlacedIntegrationEvent(
        Long wineBatchId,
        Long orderId,
        String orderPriority,
        LocalDateTime orderedAt) {
}
