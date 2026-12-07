package com.apuwinery.platform.u202412124.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.WineOrderResource;

/**
 * Assembler that converts {@link WineOrder} aggregates into REST {@link WineOrderResource} objects.
 *
 * @author Juan Diego Flores Rios
 */
public class WineOrderResourceFromEntityAssembler {
    /**
     * Converts a wine order aggregate to its REST representation.
     *
     * @param entity wine order aggregate
     * @return wine order resource
     */
    public static WineOrderResource toResourceFromEntity(WineOrder entity) {
        return new WineOrderResource(
                entity.getId(),
                entity.getWineBatchIdValue(),
                entity.getSommelierNotesValue(),
                entity.getOrderPriority().name(),
                entity.getOrderedAt().format(CreateWineOrderCommandFromResourceAssembler.ORDERED_AT_FORMATTER));
    }
}
