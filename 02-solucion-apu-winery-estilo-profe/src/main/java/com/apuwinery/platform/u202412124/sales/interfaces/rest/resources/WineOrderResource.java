package com.apuwinery.platform.u202412124.sales.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Wine order resource.
 *
 * @author Juan Diego Flores Rios
 */
@Schema(
    name = "WineOrderResponse",
    description = "Wine order information response",
    example = "{\"id\": 1, \"wineBatchId\": 1, \"sommelierNotes\": \"RESERVA EXCLUSIVA: AB12CD34\", \"orderPriority\": \"HIGH\", \"orderedAt\": \"2026-07-13 10:30:00\"}"
)
public record WineOrderResource(
    @Schema(description = "Wine order identifier", example = "1")
    Long id,

    @Schema(description = "Wine batch identifier", example = "1")
    Long wineBatchId,

    @Schema(description = "Sommelier notes", example = "RESERVA EXCLUSIVA: AB12CD34")
    String sommelierNotes,

    @Schema(description = "Order priority", example = "HIGH")
    String orderPriority,

    @Schema(description = "Order date and time", example = "2026-07-13 10:30:00")
    String orderedAt
) {
}
