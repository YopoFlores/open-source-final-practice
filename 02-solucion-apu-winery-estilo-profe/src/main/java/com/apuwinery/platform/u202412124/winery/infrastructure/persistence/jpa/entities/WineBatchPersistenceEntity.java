package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.MetricsEmbeddable;
import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.converters.BatchCodePersistenceConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for wine batches.
 *
 * <p>The ripening status is intentionally not persisted. The {@code version} attribute
 * enables optimistic locking.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Entity
@Table(name = "wine_batches")
@Getter
@Setter
@NoArgsConstructor
public class WineBatchPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = BatchCodePersistenceConverter.class)
    @Column(name = "batch_code", nullable = false, unique = true, length = 15)
    private BatchCode batchCode;

    @Column(name = "bottle_estimate", nullable = false)
    private Integer bottleEstimate;

    @Embedded
    private MetricsEmbeddable fermentationMetrics;

    @Column(name = "last_order_id")
    private Long lastOrderId;

    @Column(name = "last_order_critical", nullable = false)
    private boolean lastOrderCritical;

    @Version
    @Column(name = "version")
    private Long version;
}
