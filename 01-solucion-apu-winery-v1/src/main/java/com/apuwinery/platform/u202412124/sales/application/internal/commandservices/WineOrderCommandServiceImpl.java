package com.apuwinery.platform.u202412124.sales.application.internal.commandservices;

import com.apuwinery.platform.u202412124.sales.application.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202412124.sales.application.commandservices.WineOrderCommandService;
import com.apuwinery.platform.u202412124.sales.application.internal.outboundservices.acl.ExternalWineryService;
import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotFoundException;
import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotReadyException;
import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.domain.repositories.WineOrderRepository;
import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link WineOrderCommandService}.
 * <ol>
 *     <li>Creates the order, applying the domain invariants (400).</li>
 *     <li>Validates the wine batch through the Anti-Corruption Layer (404 / 422).</li>
 *     <li>Saves the order.</li>
 *     <li>Emits the {@code OrderPlacedEvent}, delivered to the winery context after commit.</li>
 * </ol>
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineOrderCommandServiceImpl implements WineOrderCommandService {

    private final WineOrderRepository wineOrderRepository;
    private final ExternalWineryService externalWineryService;
    private final ApplicationEventPublisher eventPublisher;

    /**
     * Creates the command service.
     *
     * @param wineOrderRepository   the wine order repository
     * @param externalWineryService the winery anti-corruption layer
     * @param eventPublisher        the domain event publisher
     */
    public WineOrderCommandServiceImpl(WineOrderRepository wineOrderRepository,
                                       ExternalWineryService externalWineryService,
                                       ApplicationEventPublisher eventPublisher) {
        this.wineOrderRepository = wineOrderRepository;
        this.externalWineryService = externalWineryService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(CreateWineOrderCommand command) {
        var wineOrder = new WineOrder(command.wineBatchId(), command.sommelierNotes(),
                command.orderPriority(), command.orderedAt());

        try {
            externalWineryService.validateWineBatchIsReadyForOrders(command.wineBatchId());
        } catch (WineBatchNotFoundException exception) {
            return Result.failure(ApplicationError.notFound("WineBatch",
                    String.valueOf(command.wineBatchId().value())));
        } catch (WineBatchNotReadyException exception) {
            return Result.failure(ApplicationError.businessRuleViolation("wine-batch-ripening",
                    "wine-order.wine-batch.fermenting"));
        }

        var savedWineOrder = wineOrderRepository.save(wineOrder);

        savedWineOrder.place();
        savedWineOrder.domainEvents().forEach(eventPublisher::publishEvent);
        savedWineOrder.clearDomainEvents();

        return Result.success(savedWineOrder.getId());
    }
}
