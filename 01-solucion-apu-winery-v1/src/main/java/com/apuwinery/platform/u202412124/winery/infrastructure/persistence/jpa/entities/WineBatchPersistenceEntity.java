package com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.entities;

import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables.MetricsEmbeddable;
import com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;
import com.apuwinery.platform.u202412124.winery.infrastructure.persistence.jpa.converters.BatchCodePersistenceConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persistence entity for wine batches, mapped to table {@code wine_batches}.
 * The ripening status is intentionally not persisted.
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
    @Column(nullable = false, unique = true, length = 15)
    private BatchCode batchCode;

    @Column(nullable = false)
    private Integer bottleEstimate;

    @Embedded
    private MetricsEmbeddable fermentationMetrics;

    @Column
    private Long lastOrderId;

    @Column(nullable = false)
    private boolean criticalDispatchActive;

    /** Version attribute for optimistic locking. */
    @Version
    private Long version;
}
