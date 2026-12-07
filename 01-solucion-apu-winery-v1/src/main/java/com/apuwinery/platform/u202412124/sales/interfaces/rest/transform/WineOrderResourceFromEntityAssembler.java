package com.apuwinery.platform.u202412124.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.WineOrderResource;

/**
 * Assembler that converts a {@link WineOrder} aggregate into a flat {@link WineOrderResource}.
 *
 * @author Juan Diego Flores Rios
 */
public final class WineOrderResourceFromEntityAssembler {

    private WineOrderResourceFromEntityAssembler() { }

    /**
     * Converts an aggregate into a flat resource.
     *
     * @param entity the wine order aggregate
     * @return the resource
     */
    public static WineOrderResource toResourceFromEntity(WineOrder entity) {
        return new WineOrderResource(
                entity.getId(),
                entity.getWineBatchId().value(),
                entity.getSommelierNotes().value(),
                entity.getOrderPriority().name(),
                entity.getOrderedAt().format(CreateWineOrderCommandFromResourceAssembler.ORDERED_AT_FORMATTER));
    }
}
