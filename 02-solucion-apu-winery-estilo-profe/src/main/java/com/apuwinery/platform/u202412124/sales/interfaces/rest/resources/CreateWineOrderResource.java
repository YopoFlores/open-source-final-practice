package com.apuwinery.platform.u202412124.sales.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Create wine order resource.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "CreateWineOrderRequest",
    description = "Request payload for placing a new wine order",
    example = "{\"wineBatchId\": 1, \"sommelierNotes\": \"RESERVA EXCLUSIVA: AB12CD34\", \"orderPriority\": \"HIGH\", \"orderedAt\": \"2026-07-13 10:30:00\"}"
)
public record CreateWineOrderResource(
    @Schema(description = "Wine batch identifier", example = "1")
    Long wineBatchId,

    @Schema(description = "Sommelier notes starting with 'RESERVA EXCLUSIVA:' followed by an 8-character alphanumeric code",
            example = "RESERVA EXCLUSIVA: AB12CD34")
    String sommelierNotes,

    @Schema(description = "Order priority", example = "HIGH", allowableValues = {"LOW", "MEDIUM", "HIGH", "CRITICAL"})
    String orderPriority,

    @Schema(description = "Order date and time with pattern yyyy-MM-dd HH:mm:ss, not later than now",
            example = "2026-07-13 10:30:00")
    String orderedAt
) {
}
