package com.apuwinery.platform.u202412124.winery.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Wine batch resource.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "WineBatchResponse",
    description = "Wine batch information response",
    example = "{\"id\": 1, \"batchCode\": \"APU-BATCH-00011\", \"bottleEstimate\": 350, \"phLevel\": 3.5, \"sugarDensity\": 4.25, \"lastOrderId\": null, \"ripeningStatus\": \"READY\"}"
)
public record WineBatchResource(
    @Schema(description = "Wine batch identifier", example = "1")
    Long id,

    @Schema(description = "Unique batch code", example = "APU-BATCH-00011")
    String batchCode,

    @Schema(description = "Estimated number of bottles (50 to 1500)", example = "350")
    Integer bottleEstimate,

    @Schema(description = "Acidity (pH) level", example = "3.5")
    Double phLevel,

    @Schema(description = "Sugar density", example = "4.25")
    Double sugarDensity,

    @Schema(description = "Last registered order identifier", example = "1")
    Long lastOrderId,

    @Schema(description = "Calculated ripening status", example = "READY", allowableValues = {"READY", "FERMENTING"})
    String ripeningStatus
) {
}
