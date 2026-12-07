package com.apuwinery.platform.u202412124.sales.domain.model.valueobjects;

/**
 * Value object for the sommelier tasting and reservation validation notes.
 * It must start strictly with {@code "RESERVA EXCLUSIVA:"} followed by an 8-character alphanumeric
 * validation code (an optional single space is allowed before the code, and free text may follow it).
 *
 * @param value the notes
 * @author Juan Diego Flores Rios
 */
public record SommelierNotes(String value) {

    private static final String SOMMELIER_NOTES_PATTERN = "^RESERVA EXCLUSIVA: ?[A-Za-z0-9]{8}(\\s.*)?$";

    /**
     * Validates the notes format.
     *
     * @throws IllegalArgumentException when the notes are null or do not match the format
     */
    public SommelierNotes {
        if (value == null || !value.matches(SOMMELIER_NOTES_PATTERN))
            throw new IllegalArgumentException("wine-order.sommelier-notes.invalid");
    }
}
