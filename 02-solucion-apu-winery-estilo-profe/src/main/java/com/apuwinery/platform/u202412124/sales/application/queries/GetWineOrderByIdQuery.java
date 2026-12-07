package com.apuwinery.platform.u202412124.sales.application.queries;

/**
 * Query to get a wine order by id.
 *
 * @param wineOrderId The wine order identifier. Cannot be null or less than 1.
 * @author Juan Diego Flores Rios
 */
public record GetWineOrderByIdQuery(Long wineOrderId) {
    /**
     * Compact constructor for GetWineOrderByIdQuery.
     *
     * @throws IllegalArgumentException if wineOrderId is null or less than 1.
     */
    public GetWineOrderByIdQuery {
        if (wineOrderId == null || wineOrderId < 1)
            throw new IllegalArgumentException("Wine order id cannot be null or less than 1");
    }
}
