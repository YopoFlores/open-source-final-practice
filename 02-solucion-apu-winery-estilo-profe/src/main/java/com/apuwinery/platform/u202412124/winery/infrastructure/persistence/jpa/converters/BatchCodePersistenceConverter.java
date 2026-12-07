package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.converters;

import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts batch codes between the domain model and persistence column values.
 *
 * @author Juan Diego Flores Rios
 */
@Converter(autoApply = false)
public class BatchCodePersistenceConverter implements AttributeConverter<BatchCode, String> {

    @Override
    public String convertToDatabaseColumn(BatchCode attribute) {
        return attribute == null ? null : attribute.batchCode();
    }

    @Override
    public BatchCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new BatchCode(dbData);
    }
}
