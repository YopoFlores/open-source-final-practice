package com.apuwinery.platform.u202412124.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.winery.application.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Seeds the base wine batches when the application is ready. Existing batch codes are skipped,
 * so the seeding can run on every start without duplicating data.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ApplicationReadyEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    private static final List<CreateWineBatchCommand> SEED_WINE_BATCHES = List.of(
            new CreateWineBatchCommand(new BatchCode("APU-BATCH-00011"), 350, new Metrics(3.50, 4.25)),
            new CreateWineBatchCommand(new BatchCode("APU-BATCH-00032"), 120, new Metrics(3.60, 4.80)),
            new CreateWineBatchCommand(new BatchCode("APU-BATCH-00064"), 800, new Metrics(3.82, 5.10)),
            new CreateWineBatchCommand(new BatchCode("APU-BATCH-00128"), 450, new Metrics(3.45, 3.15)));

    private final WineBatchCommandService wineBatchCommandService;

    /**
     * Creates the handler.
     *
     * @param wineBatchCommandService the wine batch command service
     */
    public ApplicationReadyEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Populates the wine batches on application ready.
     *
     * @param event the application ready event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        LOGGER.info("Starting wine batches data seeding");
        SEED_WINE_BATCHES.forEach(wineBatchCommandService::handle);
        LOGGER.info("Wine batches data seeding finished");
    }
}
