package com.apuwinery.platform.u202412124.winery.application.internal.eventhandlers;

import com.apuwinery.platform.u202412124.winery.application.commands.SeedWineBatchesCommand;
import com.apuwinery.platform.u202412124.winery.application.commandservices.WineBatchCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that ensures wine batches are seeded when the application is ready.
 *
 * @author Juan Diego Flores Rios
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final WineBatchCommandService wineBatchCommandService;

    public ApplicationReadyEventHandler(WineBatchCommandService wineBatchCommandService) {
        this.wineBatchCommandService = wineBatchCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers wine batches seeding.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting to verify if wine batches seeding is needed for {} at {}", applicationName, currentTimestamp());
        var seedWineBatchesCommand = new SeedWineBatchesCommand();
        wineBatchCommandService.handle(seedWineBatchesCommand);
        log.info("Wine batches seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
