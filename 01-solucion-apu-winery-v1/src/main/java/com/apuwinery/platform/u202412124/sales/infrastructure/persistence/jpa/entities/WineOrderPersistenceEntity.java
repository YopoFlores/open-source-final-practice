package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters.SommelierNotesPersistenceConverter;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters.WineBatchIdPersistenceConverter;
import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Persistence entity for wine orders, mapped to table {@code wine_orders}.
 *
 * @author Juan Diego Flores Rios
 */
@Entity
@Table(name = "wine_orders")
@Getter
@Setter
@NoArgsConstructor
public class WineOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = WineBatchIdPersistenceConverter.class)
    @Column(nullable = false)
    private WineBatchId wineBatchId;

    @Convert(converter = SommelierNotesPersistenceConverter.class)
    @Column(nullable = false)
    private SommelierNotes sommelierNotes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private OrderPriority orderPriority;

    @Column(nullable = false)
    private LocalDateTime orderedAt;
}
