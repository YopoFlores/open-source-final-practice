package com.apuwinery.platform.u202412124.winery.domain.repositories;

import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;

import java.util.List;
import java.util.Optional;

/**
 * Winery wine batch repository port.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineBatchRepository {
    Optional<WineBatch> findById(Long id);

    List<WineBatch> findAll();

    WineBatch save(WineBatch wineBatch);

    boolean existsByBatchCode(BatchCode batchCode);
}
