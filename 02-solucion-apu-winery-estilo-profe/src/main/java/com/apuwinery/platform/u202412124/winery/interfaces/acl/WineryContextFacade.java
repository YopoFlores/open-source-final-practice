package com.apuwinery.platform.u202412124.winery.interfaces.acl;

/**
 * ACL facade that exposes Winery bounded context capabilities to other contexts.
 *
 * @author Juan Diego Flores Rios
 */
public interface WineryContextFacade {
    /**
     * Fetches the calculated ripening status of a wine batch.
     *
     * @param wineBatchId wine batch identifier
     * @return ripening status name (READY or FERMENTING), or an empty string when the wine batch is not found
     */
    String fetchRipeningStatusByWineBatchId(Long wineBatchId);
}
