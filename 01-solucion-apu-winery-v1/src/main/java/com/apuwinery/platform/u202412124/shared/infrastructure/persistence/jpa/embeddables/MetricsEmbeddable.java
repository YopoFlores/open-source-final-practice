package com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Persistence representation of the {@code Metrics} value object, stored as columns
 * {@code ph_level} and {@code sugar_density} in the owner table.
 *
 * @author Juan Diego Flores Rios
 */
@Embeddable
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MetricsEmbeddable {

    @Column(nullable = false)
    private Double phLevel;

    @Column(nullable = false)
    private Double sugarDensity;
}
