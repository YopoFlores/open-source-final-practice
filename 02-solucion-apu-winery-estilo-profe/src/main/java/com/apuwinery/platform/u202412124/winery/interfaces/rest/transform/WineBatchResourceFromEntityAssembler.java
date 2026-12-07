package com.apuwinery.platform.u202412124.winery.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.interfaces.rest.resources.WineBatchResource;

/**
 * Assembler that converts {@link WineBatch} aggregates into REST {@link WineBatchResource} objects.
 *
 * @author Juan Diego Flores Rios
 */
public class WineBatchResourceFromEntityAssembler {
    /**
     * Converts a wine batch aggregate to its REST representation.
     *
     * @param entity wine batch aggregate
     * @return wine batch resource
     */
    public static WineBatchResource toResourceFromEntity(WineBatch entity) {
        return new WineBatchResource(
                entity.getId(),
                entity.getBatchCodeValue(),
                entity.getBottleEstimate(),
                entity.getPhLevel(),
                entity.getSugarDensity(),
                entity.getLastOrderId(),
                entity.getRipeningStatus().name());
    }
}
