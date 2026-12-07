package com.apuwinery.platform.u202412124.sales.application.commands;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;

import java.time.LocalDateTime;

/**
 * Command to place a wine order.
 *
 * @param wineBatchId    The wine batch identifier. Cannot be null or less than 1.
 * @param sommelierNotes The sommelier notes. Cannot be null or blank.
 * @param orderPriority  The order priority. Cannot be null.
 * @param orderedAt      The order date and time. Cannot be null.
 * @author Juan Diego Flores Rios
 */
public record CreateWineOrderCommand(Long wineBatchId, String sommelierNotes, OrderPriority orderPriority,
                                     LocalDateTime orderedAt) {
    /**
     * Compact constructor for CreateWineOrderCommand.
     *
     * @throws IllegalArgumentException if a value is null, blank or less than 1.
     */
    public CreateWineOrderCommand {
        if (wineBatchId == null || wineBatchId < 1)
            throw new IllegalArgumentException("Wine batch id cannot be null or less than 1");
        if (sommelierNotes == null || sommelierNotes.isBlank())
            throw new IllegalArgumentException("Sommelier notes cannot be null or blank");
        if (orderPriority == null) throw new IllegalArgumentException("Order priority is required");
        if (orderedAt == null) throw new IllegalArgumentException("Ordered at is required");
    }
}
