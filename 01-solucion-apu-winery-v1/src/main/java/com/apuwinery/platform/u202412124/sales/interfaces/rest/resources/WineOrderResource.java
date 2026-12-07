package com.apuwinery.platform.u202412124.sales.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Flat response resource for a wine order (audit attributes and ripening status excluded).
 *
 * @param id             the identifier
 * @param wineBatchId    the wine batch identifier
 * @param sommelierNotes the sommelier notes
 * @param orderPriority  the order priority
 * @param orderedAt      the order date and time (yyyy-MM-dd HH:mm:ss)
 * @author Juan Diego Flores Rios
 */
@Schema(description = "Placed wine order")
public record WineOrderResource(
        @Schema(description = "Wine order identifier", example = "1") Long id,
        @Schema(description = "Wine batch identifier", example = "1") Long wineBatchId,
        @Schema(description = "Sommelier notes", example = "RESERVA EXCLUSIVA: AB12CD34") String sommelierNotes,
        @Schema(description = "Order priority", example = "HIGH") String orderPriority,
        @Schema(description = "Order date and time", example = "2026-07-13 10:30:00") String orderedAt) { }
