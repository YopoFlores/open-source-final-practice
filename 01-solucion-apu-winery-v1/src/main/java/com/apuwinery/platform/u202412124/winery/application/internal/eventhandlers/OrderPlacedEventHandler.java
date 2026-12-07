package com.apuwinery.platform.u202412124.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202412124.sales.domain.model.events.OrderPlacedEvent;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterOrderPlacementCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Winery event handler for the distributed {@link OrderPlacedEvent} emitted by the sales bounded context.
 * <ul>
 *     <li>Idempotent: an order already registered on the batch is ignored.</li>
 *     <li>Runs in a single, isolated new transaction (atomic update of the batch).</li>
 *     <li>The {@code WineBatch} persistence entity uses optimistic locking ({@code @Version}).</li>
 *     <li>Updates {@code lastOrderId}; CRITICAL orders temporarily block bottling.</li>
 * </ul>
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class OrderPlacedEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderPlacedEventHandler.class);

    private final WineBatchCommandService wineBatchCommandService;

    /**
     * Creates the handler.
     *
     * @param wineBatchCommandService the wine batch command service
     */
    public OrderPlacedEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Handles the order placed event after the sales transaction commits.
     *
     * @param event the order placed event
     */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(OrderPlacedEvent event) {
        var command = new RegisterOrderPlacementCommand(event.wineBatchId(), event.orderId(),
                event.orderPriority() == OrderPriority.CRITICAL);
        var result = wineBatchCommandService.handle(command);
        if (result instanceof Result.Failure<Long, ApplicationError> failure)
            LOGGER.warn("Order {} could not be registered on wine batch {}: {}",
                    event.orderId(), event.wineBatchId(), failure.error());
        else
            LOGGER.info("Order {} registered on wine batch {}", event.orderId(), event.wineBatchId());
    }
}
