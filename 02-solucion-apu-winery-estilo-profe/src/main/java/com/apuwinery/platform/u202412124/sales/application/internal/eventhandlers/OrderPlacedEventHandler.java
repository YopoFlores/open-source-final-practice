package com.apuwinery.platform.u202412124.sales.application.internal.eventhandlers;

import com.apuwinery.platform.u202412124.sales.domain.model.events.OrderPlacedEvent;
import com.apuwinery.platform.u202412124.sales.interfaces.events.OrderPlacedIntegrationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Internal application-layer handler for the {@link OrderPlacedEvent} domain event.
 *
 * <p>Translates the internal domain event into an {@link OrderPlacedIntegrationEvent}
 * and re-publishes it on the Spring event bus. This is the only place where the domain
 * event crosses the boundary between the domain layer and the published language of the
 * {@code sales} bounded context.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Service("salesOrderPlacedEventHandler")
public class OrderPlacedEventHandler {

    private final ApplicationEventPublisher eventPublisher;

    /**
     * Constructor.
     *
     * @param eventPublisher Spring application event publisher
     */
    public OrderPlacedEventHandler(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Receives the internal {@link OrderPlacedEvent} and publishes the
     * corresponding {@link OrderPlacedIntegrationEvent} for cross-context consumers.
     *
     * @param event the internal domain event
     */
    @EventListener
    public void on(OrderPlacedEvent event) {
        eventPublisher.publishEvent(new OrderPlacedIntegrationEvent(
                event.wineBatchId(),
                event.orderId(),
                event.orderPriority().name(),
                event.orderedAt()));
    }
}
