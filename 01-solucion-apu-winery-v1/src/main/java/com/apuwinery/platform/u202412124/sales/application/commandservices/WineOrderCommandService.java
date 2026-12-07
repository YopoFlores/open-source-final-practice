package com.apuwinery.platform.u202412124.sales.application.commandservices;

import com.apuwinery.platform.u202412124.sales.application.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;

/**
 * Command service for {@code WineOrder} write operations.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderCommandService {

    /**
     * Places a new wine order.
     *
     * @param command the create command
     * @return the new order identifier or an error
     */
    Result<Long, ApplicationError> handle(CreateWineOrderCommand command);
}
