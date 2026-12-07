package com.apuwinery.platform.u202412124.winery.application.internal.commandservices;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.winery.application.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterOrderPlacementCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.repositories.WineBatchRepository;
import org.springframework.stereotype.Service;

/**
 * Implementation of {@link WineBatchCommandService}.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineBatchCommandServiceImpl implements WineBatchCommandService {

    private final WineBatchRepository wineBatchRepository;

    /**
     * Creates the command service.
     *
     * @param wineBatchRepository the wine batch repository
     */
    public WineBatchCommandServiceImpl(WineBatchRepository wineBatchRepository) {
        this.wineBatchRepository = wineBatchRepository;
    }

    /**
     * {@inheritDoc}
     * <p>Rejects the creation when the batch code already exists (HTTP 409).</p>
     */
    @Override
    public Result<Long, ApplicationError> handle(CreateWineBatchCommand command) {
        if (wineBatchRepository.existsByBatchCode(command.batchCode()))
            return Result.failure(ApplicationError.conflict("WineBatch", "wine-batch.batch-code.duplicated"));
        var wineBatch = new WineBatch(command.batchCode(), command.bottleEstimate(), command.fermentationMetrics());
        try {
            wineBatch = wineBatchRepository.save(wineBatch);
        } catch (Exception exception) {
            return Result.failure(ApplicationError.unexpected("create-wine-batch", exception.getMessage()));
        }
        return Result.success(wineBatch.getId());
    }

    /**
     * {@inheritDoc}
     * <p>Idempotent: if the order was already registered, the batch is not modified again.
     * Concurrency is protected by optimistic locking on save.</p>
     */
    @Override
    public Result<Long, ApplicationError> handle(RegisterOrderPlacementCommand command) {
        var wineBatch = wineBatchRepository.findById(command.wineBatchId());
        if (wineBatch.isEmpty())
            return Result.failure(ApplicationError.notFound("WineBatch", String.valueOf(command.wineBatchId())));
        var batch = wineBatch.get();
        if (batch.hasRegisteredOrder(command.orderId()))
            return Result.success(batch.getId());
        batch.registerOrderPlacement(command.orderId(), command.critical());
        return Result.success(wineBatchRepository.save(batch).getId());
    }
}
