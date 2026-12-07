package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.assemblers;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.entities.WineOrderPersistenceEntity;

/**
 * Assembler between the {@link WineOrder} aggregate and its persistence entity.
 *
 * @author Juan Diego Flores Rios
 */
public final class WineOrderPersistenceAssembler {

    private WineOrderPersistenceAssembler() { }

    /**
     * Converts a persistence entity into a domain aggregate.
     *
     * @param entity the persistence entity
     * @return the aggregate
     */
    public static WineOrder toDomainFromPersistence(WineOrderPersistenceEntity entity) {
        if (entity == null) return null;
        return WineOrder.reconstitute(entity.getId(), entity.getWineBatchId(), entity.getSommelierNotes(),
                entity.getOrderPriority(), entity.getOrderedAt());
    }

    /**
     * Converts a domain aggregate into a persistence entity.
     *
     * @param wineOrder the aggregate
     * @return the persistence entity
     */
    public static WineOrderPersistenceEntity toPersistenceFromDomain(WineOrder wineOrder) {
        if (wineOrder == null) return null;
        var entity = new WineOrderPersistenceEntity();
        if (wineOrder.getId() != null) entity.setId(wineOrder.getId());
        entity.setWineBatchId(wineOrder.getWineBatchId());
        entity.setSommelierNotes(wineOrder.getSommelierNotes());
        entity.setOrderPriority(wineOrder.getOrderPriority());
        entity.setOrderedAt(wineOrder.getOrderedAt());
        return entity;
    }
}
