package com.apuwinery.platform.u202412124.winery.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.interfaces.rest.resources.WineBatchResource;

/**
 * Assembler that converts a {@link WineBatch} aggregate into a {@link WineBatchResource}.
 *
 * @author Juan Diego Flores Rios
 */
public final class WineBatchResourceFromEntityAssembler {

    private WineBatchResourceFromEntityAssembler() { }

    /**
     * Converts an aggregate into a flat resource.
     *
     * @param entity the wine batch aggregate
     * @return the resource
     */
    public static WineBatchResource toResourceFromEntity(WineBatch entity) {
        return new WineBatchResource(
                entity.getId(),
                entity.getBatchCode().value(),
                entity.getBottleEstimate(),
                entity.getFermentationMetrics().phLevel(),
                entity.getFermentationMetrics().sugarDensity(),
                entity.getLastOrderId(),
                entity.getRipeningStatus().name());
    }
}
