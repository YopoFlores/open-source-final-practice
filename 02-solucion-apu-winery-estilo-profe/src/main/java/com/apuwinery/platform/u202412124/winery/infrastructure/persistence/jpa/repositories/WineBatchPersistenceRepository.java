package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.repositories;

import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for wine batch persistence entities.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public interface WineBatchPersistenceRepository extends JpaRepository<WineBatchPersistenceEntity, Long> {
    boolean existsByBatchCode(BatchCode batchCode);
}
