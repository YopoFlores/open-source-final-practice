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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service that executes wine order commands.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineOrderCommandServiceImpl implements WineOrderCommandService {
    private final WineOrderRepository wineOrderRepository;
    private final ExternalWineryService externalWineryService;

    public WineOrderCommandServiceImpl(WineOrderRepository wineOrderRepository, ExternalWineryService externalWineryService) {
        this.wineOrderRepository = wineOrderRepository;
        this.externalWineryService = externalWineryService;
    }

    /**
     * Places a wine order.
     *
     * <p>The wine batch is validated through the ACL: a missing wine batch returns a not found error
     * and a FERMENTING wine batch returns a business rule violation. The {@code OrderPlacedEvent}
     * is published by the repository adapter once the order is persisted.</p>
     *
     * @param command command containing the wine order data
     * @return created wine order id or an application error
     */
    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(CreateWineOrderCommand command) {
        var wineOrder = new WineOrder(command.wineBatchId(), command.sommelierNotes(),
                command.orderPriority(), command.orderedAt());
        try {
            externalWineryService.validateWineBatchIsReady(wineOrder.getWineBatchId());
        } catch (WineBatchNotFoundException e) {
            return Result.failure(ApplicationError.notFound("WineBatch", command.wineBatchId().toString()));
        } catch (WineBatchNotReadyException e) {
            return Result.failure(ApplicationError.businessRuleViolation("wine-batch-ripening", e.getMessage()));
        }
        var savedWineOrder = wineOrderRepository.save(wineOrder);
        return Result.success(savedWineOrder.getId());
    }
}
