package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.assemblers;

import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.MetricsEmbeddable;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities.WineBatchPersistenceEntity;

/**
 * Static assembler between wine batch domain and persistence representations.
 *
 * @author Juan Diego Flores Rios
 */
public final class WineBatchPersistenceAssembler {

    private WineBatchPersistenceAssembler() {
    }

    public static WineBatch toDomainFromPersistence(WineBatchPersistenceEntity entity) {
        if (entity == null) return null;
        return WineBatch.reconstitute(
                entity.getId(),
                entity.getBatchCode(),
                entity.getBottleEstimate(),
                new Metrics(
                        entity.getFermentationMetrics().getPhLevel(),
                        entity.getFermentationMetrics().getSugarDensity()),
                entity.getLastOrderId(),
                entity.isLastOrderCritical(),
                entity.getVersion());
    }

    public static WineBatchPersistenceEntity toPersistenceFromDomain(WineBatch wineBatch) {
        if (wineBatch == null) return null;
        var entity = new WineBatchPersistenceEntity();
        // Only set ID if the wine batch is being updated (has a non-null ID)
        // For new wine batches, leave ID null to allow JPA to generate it
        if (wineBatch.getId() != null) {
            entity.setId(wineBatch.getId());
        }
        entity.setVersion(wineBatch.getVersion());
        entity.setBatchCode(wineBatch.getBatchCode());
        return updatePersistenceFromDomain(entity, wineBatch);
    }

    /**
     * Copies the mutable state of the aggregate into a persistence entity.
     *
     * @param entity    the persistence entity
     * @param wineBatch the wine batch aggregate
     * @return the updated persistence entity
     */
    public static WineBatchPersistenceEntity updatePersistenceFromDomain(WineBatchPersistenceEntity entity, WineBatch wineBatch) {
        entity.setBottleEstimate(wineBatch.getBottleEstimate());
        entity.setFermentationMetrics(new MetricsEmbeddable(wineBatch.getPhLevel(), wineBatch.getSugarDensity()));
        entity.setLastOrderId(wineBatch.getLastOrderId());
        entity.setLastOrderCritical(wineBatch.isLastOrderCritical());
        return entity;
    }
}
