package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

/**
 * Value object representing the sommelier tasting and reservation validation notes.
 *
 * @param sommelierNotes The notes. They must start with {@code "RESERVA EXCLUSIVA:"} followed by an
 *                       8-character alphanumeric validation code.
 * @author Juan Diego Flores Rios
 */
@NullMarked
public record SommelierNotes(String sommelierNotes) {

    private static final String SOMMELIER_NOTES_PATTERN = "^RESERVA EXCLUSIVA: ?[A-Za-z0-9]{8}(\\s.*)?$";

    /**
     * Compact constructor for {@link SommelierNotes}.
     *
     * @throws IllegalArgumentException if sommelierNotes is null or does not match the required format.
     */
    public SommelierNotes {
        if (sommelierNotes == null || !sommelierNotes.matches(SOMMELIER_NOTES_PATTERN)) {
            throw new IllegalArgumentException(
                    "Sommelier notes must start with 'RESERVA EXCLUSIVA:' followed by an 8-character alphanumeric code");
        }
    }
}
