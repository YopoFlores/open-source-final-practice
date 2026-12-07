package com.apuwinery.platform.u202412124.winery.application.queries;

/**
 * Query to get a wine batch by id.
 *
 * @param wineBatchId The wine batch identifier. Cannot be null or less than 1.
 * @author Juan Diego Flores Rios
 */
public record GetWineBatchByIdQuery(Long wineBatchId) {
    /**
     * Compact constructor for GetWineBatchByIdQuery.
     *
     * @throws IllegalArgumentException if wineBatchId is null or less than 1.
     */
    public GetWineBatchByIdQuery {
        if (wineBatchId == null || wineBatchId < 1)
            throw new IllegalArgumentException("Wine batch id cannot be null or less than 1");
    }
}
