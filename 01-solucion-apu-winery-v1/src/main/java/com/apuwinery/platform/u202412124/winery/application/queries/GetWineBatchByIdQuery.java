package com.apuwinery.platform.u202412124.winery.application.queries;

/**
 * Query to retrieve a wine batch by identifier.
 *
 * @param wineBatchId the wine batch identifier
 * @author Juan Diego Flores Rios
 */
public record GetWineBatchByIdQuery(Long wineBatchId) { }
