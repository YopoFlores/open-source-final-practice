package com.apuwinery.platform.u202412124.winery.application.queryservices;

import com.apuwinery.platform.u202412124.winery.application.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202412124.winery.application.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;

import java.util.List;
import java.util.Optional;

/**
 * Application service contract for wine batch read queries.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchQueryService {
    /**
     * Handles retrieval of all wine batches.
     *
     * @param query all wine batches query
     * @return list of wine batches
     * @see GetAllWineBatchesQuery
     */
    List<WineBatch> handle(GetAllWineBatchesQuery query);

    /**
     * Handles retrieval of a wine batch by id.
     *
     * @param query wine batch id query
     * @return matching wine batch, if found
     * @see GetWineBatchByIdQuery
     */
    Optional<WineBatch> handle(GetWineBatchByIdQuery query);
}
