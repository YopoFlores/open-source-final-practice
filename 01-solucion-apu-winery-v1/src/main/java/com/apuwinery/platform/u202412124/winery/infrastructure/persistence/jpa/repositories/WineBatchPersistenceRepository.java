package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.repositories;

import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link WineBatchPersistenceEntity}.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public interface WineBatchPersistenceRepository extends JpaRepository<WineBatchPersistenceEntity, Long> {

    /**
     * Checks whether a batch code exists.
     *
     * @param batchCode the batch code
     * @return true when it exists
     */
    boolean existsByBatchCode(BatchCode batchCode);
}
