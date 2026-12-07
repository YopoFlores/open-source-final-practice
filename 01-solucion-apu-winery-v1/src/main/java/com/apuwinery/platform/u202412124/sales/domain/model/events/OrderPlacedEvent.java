package com.apuwinery.platform.u202412124.sales.domain.model.events;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Distributed domain event emitted when a valid wine order is placed.
 *
 * @param wineBatchId   the wine batch identifier
 * @param orderId       the wine order identifier
 * @param orderPriority the order priority
 * @param orderedAt     the order date and time
 * @author Juan Diego Flores Rios
 */
public record OrderPlacedEvent(Long wineBatchId, Long orderId, OrderPriority orderPriority,
                               LocalDateTime orderedAt) { }
