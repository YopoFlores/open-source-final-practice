package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.domain.repositories.WineBatchRepository;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.assemblers.WineBatchPersistenceAssembler;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.repositories.WineBatchPersistenceRepository;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Repository adapter implementing the {@link WineBatchRepository} domain port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class WineBatchRepositoryImpl implements WineBatchRepository {

    private final WineBatchPersistenceRepository wineBatchPersistenceRepository;

    /**
     * Creates the adapter.
     *
     * @param wineBatchPersistenceRepository the Spring Data repository
     */
    public WineBatchRepositoryImpl(WineBatchPersistenceRepository wineBatchPersistenceRepository) {
        this.wineBatchPersistenceRepository = wineBatchPersistenceRepository;
    }

    /**
     * Inserts a new batch or updates the managed entity of an existing one, so that audit
     * attributes are preserved and the {@code @Version} check is applied on flush.
     *
     * @param wineBatch the aggregate
     * @return the saved aggregate
     */
    @Override
    public WineBatch save(WineBatch wineBatch) {
        var entity = wineBatch.getId() == null
                ? WineBatchPersistenceAssembler.toPersistenceFromDomain(wineBatch)
                : wineBatchPersistenceRepository.findById(wineBatch.getId())
                        .map(existing -> {
                            if (!Objects.equals(existing.getVersion(), wineBatch.getVersion()))
                                throw new ObjectOptimisticLockingFailureException(
                                        WineBatchPersistenceEntity.class, wineBatch.getId());
                            return WineBatchPersistenceAssembler.updatePersistenceFromDomain(existing, wineBatch);
                        })
                        .orElseGet(() -> WineBatchPersistenceAssembler.toPersistenceFromDomain(wineBatch));
        var saved = wineBatchPersistenceRepository.saveAndFlush(entity);
        return WineBatchPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public Optional<WineBatch> findById(Long id) {
        return wineBatchPersistenceRepository.findById(id)
                .map(WineBatchPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WineBatch> findAll() {
        return wineBatchPersistenceRepository.findAll().stream()
                .map(WineBatchPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public boolean existsByBatchCode(BatchCode batchCode) {
        return wineBatchPersistenceRepository.existsByBatchCode(batchCode);
    }
}
