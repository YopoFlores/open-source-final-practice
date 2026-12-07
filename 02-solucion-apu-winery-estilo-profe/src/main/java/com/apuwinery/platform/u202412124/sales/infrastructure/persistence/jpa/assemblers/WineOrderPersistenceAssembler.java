package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.assemblers;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.entities.WineOrderPersistenceEntity;

/**
 * Static assembler between wine order domain and persistence representations.
 *
 * @author Juan Diego Flores Rios
 */
public final class WineOrderPersistenceAssembler {

    private WineOrderPersistenceAssembler() {
    }

    public static WineOrder toDomainFromPersistence(WineOrderPersistenceEntity entity) {
        if (entity == null) return null;
        return WineOrder.reconstitute(
                entity.getId(),
                entity.getWineBatchId(),
                entity.getSommelierNotes(),
                entity.getOrderPriority(),
                entity.getOrderedAt());
    }

    public static WineOrderPersistenceEntity toPersistenceFromDomain(WineOrder wineOrder) {
        if (wineOrder == null) return null;
        var entity = new WineOrderPersistenceEntity();
        // Only set ID if the wine order is being updated (has a non-null ID)
        // For new wine orders, leave ID null to allow JPA to generate it
        if (wineOrder.getId() != null) {
            entity.setId(wineOrder.getId());
        }
        entity.setWineBatchId(wineOrder.getWineBatchId());
        entity.setSommelierNotes(wineOrder.getSommelierNotes());
        entity.setOrderPriority(wineOrder.getOrderPriority());
        entity.setOrderedAt(wineOrder.getOrderedAt());
        return entity;
    }
}
