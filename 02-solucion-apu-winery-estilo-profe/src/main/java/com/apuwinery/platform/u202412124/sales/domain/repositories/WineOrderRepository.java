package com.apuwinery.platform.u202412124.sales.domain.repositories;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;

import java.util.Optional;

/**
 * Sales wine order repository port.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderRepository {
    Optional<WineOrder> findById(Long id);

    WineOrder save(WineOrder wineOrder);
}
