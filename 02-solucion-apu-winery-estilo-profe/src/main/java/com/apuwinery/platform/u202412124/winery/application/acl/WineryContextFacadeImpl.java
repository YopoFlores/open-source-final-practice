package com.apuwinery.platform.u202412124.winery.application.acl;

import com.apuwinery.platform.u202412124.winery.application.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202412124.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202412124.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

/**
 * Application-layer implementation of the Winery ACL facade.
 *
 * <p>Provides a simplified integration surface for other bounded contexts that need wine batch
 * information without coupling to Winery internal models.</p>
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineryContextFacadeImpl implements WineryContextFacade {
    private final WineBatchQueryService wineBatchQueryService;

    public WineryContextFacadeImpl(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    /**
     * Fetches the calculated ripening status of a wine batch through the Winery query service.
     *
     * @param wineBatchId wine batch identifier
     * @return ripening status name, or an empty string when the wine batch is not found
     */
    public String fetchRipeningStatusByWineBatchId(Long wineBatchId) {
        var getWineBatchByIdQuery = new GetWineBatchByIdQuery(wineBatchId);
        var wineBatch = wineBatchQueryService.handle(getWineBatchByIdQuery);
        return wineBatch.isEmpty() ? "" : wineBatch.get().getRipeningStatus().name();
    }
}
