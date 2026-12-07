package com.apuwinery.platform.u202412124.sales.domain.repositories;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;

import java.util.Optional;

/**
 * Domain repository (port) for {@link WineOrder} aggregates.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineOrderRepository {

    /**
     * Saves a wine order.
     *
     * @param wineOrder the aggregate
     * @return the saved aggregate with its identifier
     */
    WineOrder save(WineOrder wineOrder);

    /**
     * Finds a wine order by identifier.
     *
     * @param id the identifier
     * @return the wine order, if any
     */
    Optional<WineOrder> findById(Long id);
}
