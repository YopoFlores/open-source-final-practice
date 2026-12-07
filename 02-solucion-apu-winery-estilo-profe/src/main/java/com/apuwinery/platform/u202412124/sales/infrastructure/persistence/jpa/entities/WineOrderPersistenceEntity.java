package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters.SommelierNotesPersistenceConverter;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.converters.WineBatchIdPersistenceConverter;
import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for wine orders.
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
    @Column(name = "wine_batch_id", nullable = false)
    private WineBatchId wineBatchId;

    @Convert(converter = SommelierNotesPersistenceConverter.class)
    @Column(name = "sommelier_notes", nullable = false)
    private SommelierNotes sommelierNotes;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_priority", nullable = false, length = 10)
    private OrderPriority orderPriority;

    @Column(name = "ordered_at", nullable = false)
    private LocalDateTime orderedAt;
}
