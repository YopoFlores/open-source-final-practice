package com.apuwinery.platform.u202412124.sales.application.commandservices;

import com.apuwinery.platform.u202412124.sales.application.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202412124.shared.application.result.ApplicationError;
import com.apuwinery.platform.u202412124.shared.application.result.Result;

/**
 * Application service contract for commands over wine orders.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderCommandService {
    /**
     * Handles wine order placement.
     *
     * @param command command containing the wine order data
     * @return created wine order id or an application error
     */
    Result<Long, ApplicationError> handle(CreateWineOrderCommand command);
}
