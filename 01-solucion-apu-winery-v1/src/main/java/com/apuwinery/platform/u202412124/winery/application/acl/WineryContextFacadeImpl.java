package com.apuwinery.platform.u202412124.winery.application.acl;

import com.apuwinery.platform.u202412124.winery.application.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202412124.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202412124.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of {@link WineryContextFacade}.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineryContextFacadeImpl implements WineryContextFacade {

    private final WineBatchQueryService wineBatchQueryService;

    /**
     * Creates the facade.
     *
     * @param wineBatchQueryService the wine batch query service
     */
    public WineryContextFacadeImpl(WineBatchQueryService wineBatchQueryService) {
        this.wineBatchQueryService = wineBatchQueryService;
    }

    @Override
    public Optional<String> fetchRipeningStatusByWineBatchId(Long wineBatchId) {
        return wineBatchQueryService.handle(new GetWineBatchByIdQuery(wineBatchId))
                .map(wineBatch -> wineBatch.getRipeningStatus().name());
    }
}
