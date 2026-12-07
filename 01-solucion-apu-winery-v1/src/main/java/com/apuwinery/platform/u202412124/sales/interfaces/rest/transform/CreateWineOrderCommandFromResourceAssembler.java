package com.apuwinery.platform.u202412124.sales.interfaces.rest.transform;

import com.apuwinery.platform.u202412124.sales.application.commands.CreateWineOrderCommand;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.sales.interfaces.rest.resources.CreateWineOrderResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Assembler that converts a {@link CreateWineOrderResource} into a {@link CreateWineOrderCommand}.
 * It parses {@code orderedAt} with the strict pattern {@code yyyy-MM-dd HH:mm:ss}.
 *
 * @author Juan Diego Flores Rios
 */
public final class CreateWineOrderCommandFromResourceAssembler {

    /** Strict date time format used for orderedAt in requests and responses. */
    public static final DateTimeFormatter ORDERED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private CreateWineOrderCommandFromResourceAssembler() { }

    /**
     * Converts the request resource into a command, building and validating the value objects.
     *
     * @param resource the request resource
     * @return the create command
     * @throws IllegalArgumentException when a value is invalid (translated to HTTP 400)
     */
    public static CreateWineOrderCommand toCommandFromResource(CreateWineOrderResource resource) {
        return new CreateWineOrderCommand(
                new WineBatchId(resource.wineBatchId()),
                new SommelierNotes(resource.sommelierNotes()),
                OrderPriority.fromString(resource.orderPriority()),
                parseOrderedAt(resource.orderedAt()));
    }

    private static LocalDateTime parseOrderedAt(String orderedAt) {
        if (orderedAt == null || orderedAt.isBlank())
            throw new IllegalArgumentException("wine-order.ordered-at.required");
        try {
            return LocalDateTime.parse(orderedAt, ORDERED_AT_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("wine-order.ordered-at.invalid-format");
        }
    }
}
