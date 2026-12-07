package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts the {@link WineBatchId} value object to a single numeric column and back.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class WineBatchIdPersistenceConverter implements AttributeConverter<WineBatchId, Long> {

    @Override
    public Long convertToDatabaseColumn(WineBatchId attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public WineBatchId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new WineBatchId(dbData);
    }
}
