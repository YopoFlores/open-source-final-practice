package com.apuwinery.platform.u202412124.sales.application.queryservices;

import com.apuwinery.platform.u202412124.sales.application.queries.GetWineOrderByIdQuery;
import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;

import java.util.Optional;

/**
 * Query service for {@code WineOrder} read operations.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderQueryService {

    /**
     * Retrieves a wine order by identifier.
     *
     * @param query the query
     * @return the wine order, if any
     */
    Optional<WineOrder> handle(GetWineOrderByIdQuery query);
}
