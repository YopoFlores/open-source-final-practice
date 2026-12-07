package com.apuwinery.platform.u202412124.winery.application.commandservices;

import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;
import com.apuwinery.platform.u202412124.winery.application.commands.CreateWineBatchCommand;
import com.apuwinery.platform.u202412124.winery.application.commands.RegisterOrderPlacementCommand;

/**
 * Command service for {@code WineBatch} write operations.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchCommandService {

    /**
     * Creates a wine batch.
     *
     * @param command the create command
     * @return the new batch identifier or an error
     */
    Result<Long, ApplicationError> handle(CreateWineBatchCommand command);

    /**
     * Registers a placed order on a wine batch in an idempotent way.
     *
     * @param command the register command
     * @return the batch identifier or an error
     */
    Result<Long, ApplicationError> handle(RegisterOrderPlacementCommand command);
}
