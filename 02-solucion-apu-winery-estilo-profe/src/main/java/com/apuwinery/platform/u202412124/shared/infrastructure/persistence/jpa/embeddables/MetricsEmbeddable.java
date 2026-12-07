package com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * JPA embeddable representation of the {@code Metrics} value object.
 *
 * @author Juan Diego Flores Rios
 */
@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class MetricsEmbeddable {
    @Column(name = "ph_level", nullable = false)
    private Double phLevel;

    @Column(name = "sugar_density", nullable = false)
    private Double sugarDensity;

    /**
     * Creates the embeddable metrics.
     *
     * @param phLevel      the acidity (pH) level
     * @param sugarDensity the sugar density
     */
    public MetricsEmbeddable(Double phLevel, Double sugarDensity) {
        this.phLevel = phLevel;
        this.sugarDensity = sugarDensity;
    }
}
