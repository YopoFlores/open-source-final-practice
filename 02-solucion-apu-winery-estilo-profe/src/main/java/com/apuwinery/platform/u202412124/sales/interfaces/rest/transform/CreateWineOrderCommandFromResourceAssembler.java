package com.apuwinery.platform.u202412124.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.sales.application.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.CreateWineOrderResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

/**
 * Assembler to convert a CreateWineOrderResource to a CreateWineOrderCommand.
 *
 * @author Juan Diego Flores Rios
 */
public class CreateWineOrderCommandFromResourceAssembler {
    /**
     * Strict date and time formatter for the pattern {@code yyyy-MM-dd HH:mm:ss}.
     */
    public static final DateTimeFormatter ORDERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    /**
     * Converts a CreateWineOrderResource to a CreateWineOrderCommand.
     *
     * @param resource The {@link CreateWineOrderResource} resource to convert.
     * @return The {@link CreateWineOrderCommand} command that results from the conversion.
     * @throws IllegalArgumentException if the order priority or the ordered at value is invalid.
     */
    public static CreateWineOrderCommand toCommandFromResource(CreateWineOrderResource resource) {
        return new CreateWineOrderCommand(
                resource.wineBatchId(),
                resource.sommelierNotes(),
                toOrderPriority(resource.orderPriority()),
                toOrderedAt(resource.orderedAt()));
    }

    private static OrderPriority toOrderPriority(String orderPriority) {
        if (orderPriority == null || orderPriority.isBlank())
            throw new IllegalArgumentException("Order priority is required");
        try {
            return OrderPriority.valueOf(orderPriority.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Order priority must be LOW, MEDIUM, HIGH or CRITICAL");
        }
    }

    private static LocalDateTime toOrderedAt(String orderedAt) {
        if (orderedAt == null || orderedAt.isBlank())
            throw new IllegalArgumentException("Ordered at is required");
        try {
            return LocalDateTime.parse(orderedAt, ORDERED_AT_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Ordered at must follow the pattern yyyy-MM-dd HH:mm:ss");
        }
    }
}
