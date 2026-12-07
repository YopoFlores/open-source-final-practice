package com.apuwinery.platform.u202412124.winery.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Flat response resource for a wine batch (audit attributes excluded).
 *
 * @param id             the identifier
 * @param batchCode      the batch code
 * @param bottleEstimate the bottle estimate
 * @param phLevel        the acidity level
 * @param sugarDensity   the sugar density
 * @param lastOrderId    the last order identifier, nullable
 * @param ripeningStatus the calculated ripening status
 * @author Juan Diego Flores Rios
 */
@Schema(description = "Wine batch monitored by the Terroir Shield platform")
public record WineBatchResource(
        @Schema(description = "Wine batch identifier", example = "1") Long id,
        @Schema(description = "Unique batch code", example = "APU-BATCH-00011") String batchCode,
        @Schema(description = "Estimated bottles (50 to 1500)", example = "350") Integer bottleEstimate,
        @Schema(description = "Acidity (pH) level", example = "3.5") Double phLevel,
        @Schema(description = "Sugar density", example = "4.25") Double sugarDensity,
        @Schema(description = "Last order identifier registered on the batch", example = "1", nullable = true)
        Long lastOrderId,
        @Schema(description = "Calculated ripening status (READY or FERMENTING)", example = "READY")
        String ripeningStatus) { }
