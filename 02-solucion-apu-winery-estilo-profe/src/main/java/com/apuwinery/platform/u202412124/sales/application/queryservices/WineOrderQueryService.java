package com.apuwinery.platform.u202412124.sales.application.queryservices;

import com.apuwinery.platform.u202412124.sales.application.queries.GetWineOrderByIdQuery;
import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;

import java.util.Optional;

/**
 * Application service contract for wine order read queries.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderQueryService {
    /**
     * Handles retrieval of a wine order by id.
     *
     * @param query wine order id query
     * @return matching wine order, if found
     * @see GetWineOrderByIdQuery
     */
    Optional<WineOrder> handle(GetWineOrderByIdQuery query);
}
