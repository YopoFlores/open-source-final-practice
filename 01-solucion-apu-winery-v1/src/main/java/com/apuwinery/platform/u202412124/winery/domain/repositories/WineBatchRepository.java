package com.apuwinery.platform.u202412124.winery.domain.repositories;

import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository (port) for {@link WineBatch} aggregates.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchRepository {

    /**
     * Saves a wine batch.
     *
     * @param wineBatch the aggregate
     * @return the saved aggregate with its identifier
     */
    WineBatch save(WineBatch wineBatch);

    /**
     * Finds a wine batch by identifier.
     *
     * @param id the identifier
     * @return the wine batch, if any
     */
    Optional<WineBatch> findById(Long id);

    /**
     * Retrieves all wine batches.
     *
     * @return the list of wine batches
     */
    List<WineBatch> findAll();

    /**
     * Checks whether a batch code already exists.
     *
     * @param batchCode the batch code
     * @return true when it exists
     */
    boolean existsByBatchCode(BatchCode batchCode);
}
