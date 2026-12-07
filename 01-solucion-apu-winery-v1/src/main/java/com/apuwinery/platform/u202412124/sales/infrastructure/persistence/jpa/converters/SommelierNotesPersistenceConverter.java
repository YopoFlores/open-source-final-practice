package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts the {@link SommelierNotes} value object to a single string column and back.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class SommelierNotesPersistenceConverter implements AttributeConverter<SommelierNotes, String> {

    @Override
    public String convertToDatabaseColumn(SommelierNotes attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public SommelierNotes convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new SommelierNotes(dbData);
    }
}
