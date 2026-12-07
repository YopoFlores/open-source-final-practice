package com.apuwinery.platform.u202412124.winery.interfaces.acl;

import java.util.Optional;

/**
 * Facade exposed by the winery bounded context to other bounded contexts.
 * It only exchanges primitive types to avoid leaking winery domain concepts.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineryContextFacade {

    /**
     * Fetches the calculated ripening status of a wine batch.
     *
     * @param wineBatchId the wine batch identifier
     * @return the ripening status name (READY or FERMENTING), or empty when the batch does not exist
     */
    Optional<String> fetchRipeningStatusByWineBatchId(Long wineBatchId);
}
