package com.apuwinery.platform.u202412124.winery.application.queryservices;

import com.apuwinery.platform.u202412124.winery.application.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202412124.winery.application.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;

import java.util.List;
import java.util.Optional;

/**
 * Query service for {@code WineBatch} read operations.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchQueryService {

    /**
     * Retrieves all wine batches.
     *
     * @param query the query
     * @return the list of wine batches
     */
    List<WineBatch> handle(GetAllWineBatchesQuery query);

    /**
     * Retrieves a wine batch by identifier.
     *
     * @param query the query
     * @return the wine batch, if any
     */
    Optional<WineBatch> handle(GetWineBatchByIdQuery query);
}
