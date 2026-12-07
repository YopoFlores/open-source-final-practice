package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts wine batch IDs between the domain model and persistence column values.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class WineBatchIdPersistenceConverter implements AttributeConverter<WineBatchId, Long> {

    @Override
    public Long convertToDatabaseColumn(WineBatchId attribute) {
        return attribute == null ? null : attribute.wineBatchId();
    }

    @Override
    public WineBatchId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new WineBatchId(dbData);
    }
}
