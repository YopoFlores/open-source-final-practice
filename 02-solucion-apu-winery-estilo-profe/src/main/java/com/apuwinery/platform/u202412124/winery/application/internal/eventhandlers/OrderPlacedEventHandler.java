package com.apuwinery.platform.u202412124.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202412124.sales.interfaces.events.OrderPlacedIntegrationEvent;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterPlacedOrderCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Application-layer event handler for {@link OrderPlacedIntegrationEvent}.
 *
 * <p>When a wine order is placed in the {@code sales} bounded context, this handler updates
 * the {@code lastOrderId} of the related {@code WineBatch}:</p>
 * <ul>
 *     <li>It is idempotent: an order id already registered on the wine batch is ignored.</li>
 *     <li>It runs inside a single isolated transaction ({@code REQUIRES_NEW}).</li>
 *     <li>Concurrent updates are prevented by optimistic locking ({@code @Version}) on the wine batch.</li>
 * </ul>
 *
 * <p>Note: this handler references {@code sales.interfaces.events} — the published language of the
 * {@code sales} context — never an internal domain type from {@code sales.domain}.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Service("wineryOrderPlacedEventHandler")
@Slf4j
public class OrderPlacedEventHandler {
    private static final String CRITICAL_PRIORITY = "CRITICAL";

    private final WineBatchCommandService wineBatchCommandService;

    /**
     * Constructor.
     *
     * @param wineBatchCommandService the wine batch command service
     * @see WineBatchCommandService
     */
    public OrderPlacedEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Handles the {@link OrderPlacedIntegrationEvent} after the sales transaction commits.
     *
     * @param event the {@link OrderPlacedIntegrationEvent} published by the {@code sales} context
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(OrderPlacedIntegrationEvent event) {
        var command = new RegisterPlacedOrderCommand(
                event.wineBatchId(),
                event.orderId(),
                CRITICAL_PRIORITY.equals(event.orderPriority()));
        var result = wineBatchCommandService.handle(command);

        if (result instanceof com.apuwinery.platform.u202412124.shared.application.result.Result.Failure(var error)) {
            log.warn("Failed to register order {} on wine batch {}: {}",
                    event.orderId(), event.wineBatchId(), error.message());
        }
    }
}
