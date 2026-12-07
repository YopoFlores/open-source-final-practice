package com.apuwinery.platform.u202412124.winery.application.internal.commandservices;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.winery.application.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterPlacedOrderCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.SeedWineBatchesCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.domain.repositories.WineBatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service that executes wine batch commands.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineBatchCommandServiceImpl implements WineBatchCommandService {
    private final WineBatchRepository wineBatchRepository;

    public WineBatchCommandServiceImpl(WineBatchRepository wineBatchRepository) {
        this.wineBatchRepository = wineBatchRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateWineBatchCommand command) {
        var batchCode = new BatchCode(command.batchCode());
        if (wineBatchRepository.existsByBatchCode(batchCode)) {
            return Result.failure(ApplicationError.conflict("WineBatch",
                    "Wine batch with code '%s' already exists".formatted(command.batchCode())));
        }
        try {
            var wineBatch = new WineBatch(batchCode, command.bottleEstimate(),
                    new Metrics(command.phLevel(), command.sugarDensity()));
            wineBatch = wineBatchRepository.save(wineBatch);
            return Result.success(wineBatch.getId());
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-wine-batch", e.getMessage()));
        }
    }

    /**
     * Seeds the base wine batches, skipping the batch codes that already exist.
     *
     * @param command seed command
     */
    @Override
    public void handle(SeedWineBatchesCommand command) {
        List.of(
                new CreateWineBatchCommand("APU-BATCH-00011", 350, 3.50, 4.25),
                new CreateWineBatchCommand("APU-BATCH-00032", 120, 3.60, 4.80),
                new CreateWineBatchCommand("APU-BATCH-00064", 800, 3.82, 5.10),
                new CreateWineBatchCommand("APU-BATCH-00128", 450, 3.45, 3.15)
        ).forEach(createWineBatchCommand -> {
            if (!wineBatchRepository.existsByBatchCode(new BatchCode(createWineBatchCommand.batchCode())))
                handle(createWineBatchCommand);
        });
    }

    /**
     * Registers a placed order on the wine batch in an idempotent way.
     * If the order was already registered, the wine batch is not modified again.
     *
     * @param command command containing the wine batch id, order id and priority flag
     * @return updated wine batch id or an application error
     */
    @Override
    public Result<Long, ApplicationError> handle(RegisterPlacedOrderCommand command) {
        return wineBatchRepository.findById(command.wineBatchId()).map(wineBatch -> {
            if (wineBatch.hasRegisteredOrder(command.orderId()))
                return Result.<Long, ApplicationError>success(wineBatch.getId());
            wineBatch.registerPlacedOrder(command.orderId(), command.critical());
            return Result.<Long, ApplicationError>success(wineBatchRepository.save(wineBatch).getId());
        }).orElseGet(() -> Result.failure(ApplicationError.notFound("WineBatch", command.wineBatchId().toString())));
    }
}
