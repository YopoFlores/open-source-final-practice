package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202412124.shared.infrastructure.events.DomainEventPublisher;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.domain.repositories.WineBatchRepository;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.assemblers.WineBatchPersistenceAssembler;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.repositories.WineBatchPersistenceRepository;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Repository adapter that bridges the wine batch domain repository port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class WineBatchRepositoryImpl implements WineBatchRepository {

    private final WineBatchPersistenceRepository wineBatchPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public WineBatchRepositoryImpl(
            WineBatchPersistenceRepository wineBatchPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.wineBatchPersistenceRepository = wineBatchPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<WineBatch> findById(Long id) {
        return wineBatchPersistenceRepository.findById(id).map(WineBatchPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WineBatch> findAll() {
        return wineBatchPersistenceRepository.findAll().stream()
                .map(WineBatchPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    /**
     * Saves a wine batch. New wine batches are inserted; existing ones update the managed entity,
     * so audit attributes are preserved and the {@code @Version} optimistic lock is verified.
     *
     * @param wineBatch the wine batch aggregate
     * @return the saved wine batch
     * @throws ObjectOptimisticLockingFailureException if the wine batch was modified concurrently
     */
    @Override
    public WineBatch save(WineBatch wineBatch) {
        var entity = wineBatch.getId() == null
                ? WineBatchPersistenceAssembler.toPersistenceFromDomain(wineBatch)
                : wineBatchPersistenceRepository.findById(wineBatch.getId())
                        .map(existingEntity -> {
                            if (!Objects.equals(existingEntity.getVersion(), wineBatch.getVersion()))
                                throw new ObjectOptimisticLockingFailureException(
                                        WineBatchPersistenceEntity.class, wineBatch.getId());
                            return WineBatchPersistenceAssembler.updatePersistenceFromDomain(existingEntity, wineBatch);
                        })
                        .orElseGet(() -> WineBatchPersistenceAssembler.toPersistenceFromDomain(wineBatch));
        var saved = wineBatchPersistenceRepository.saveAndFlush(entity);
        var savedWineBatch = WineBatchPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(wineBatch);
        return savedWineBatch;
    }

    @Override
    public boolean existsByBatchCode(BatchCode batchCode) {
        return wineBatchPersistenceRepository.existsByBatchCode(batchCode);
    }
}
