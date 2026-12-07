package com.apuwinery.platform.u202412124.sales.application.queries;

/**
 * Query to retrieve a wine order by identifier.
 *
 * @param wineOrderId the wine order identifier
 * @author Juan Diego Flores Rios
 */
public record GetWineOrderByIdQuery(Long wineOrderId) { }
