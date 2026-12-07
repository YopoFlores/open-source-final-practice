package com.apuwinery.platform.u202412124.winery.application.commandservices;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.winery.application.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterPlacedOrderCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.SeedWineBatchesCommand;

/**
 * Application service contract for commands over wine batches.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchCommandService {
    /**
     * Handles wine batch creation.
     *
     * @param command command containing the wine batch data
     * @return created wine batch id or an application error
     */
    Result<Long, ApplicationError> handle(CreateWineBatchCommand command);

    /**
     * Handles the seeding of the base wine batches.
     *
     * @param command seed command
     */
    void handle(SeedWineBatchesCommand command);

    /**
     * Handles the registration of a placed order on a wine batch.
     *
     * @param command command containing the wine batch id, order id and priority flag
     * @return updated wine batch id or an application error
     */
    Result<Long, ApplicationError> handle(RegisterPlacedOrderCommand command);
}
