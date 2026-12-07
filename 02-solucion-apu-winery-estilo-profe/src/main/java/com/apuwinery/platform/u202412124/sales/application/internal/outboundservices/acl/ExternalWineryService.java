package com.apuwinery.platform.u202412124.sales.application.internal.outboundservices.acl;

import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotFoundException;
import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotReadyException;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

/**
 * ACL service used by the `Sales` bounded context to interact with Winery capabilities.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ExternalWineryService {
    private static final String FERMENTING_STATUS = "FERMENTING";

    private final WineryContextFacade wineryContextFacade;

    /**
     * Creates the service with the Winery ACL facade dependency.
     *
     * @param wineryContextFacade winery bounded-context facade
     */
    public ExternalWineryService(WineryContextFacade wineryContextFacade) {
        this.wineryContextFacade = wineryContextFacade;
    }

    /**
     * Validates that the wine batch exists and is ready to receive orders,
     * translating the winery ripening status into sales domain exceptions.
     *
     * @param wineBatchId wine batch identifier
     * @throws WineBatchNotFoundException if the wine batch does not exist
     * @throws WineBatchNotReadyException if the wine batch ripening status is FERMENTING
     */
    public void validateWineBatchIsReady(WineBatchId wineBatchId) {
        var ripeningStatus = wineryContextFacade.fetchRipeningStatusByWineBatchId(wineBatchId.wineBatchId());
        if (ripeningStatus.isEmpty()) throw new WineBatchNotFoundException(wineBatchId.wineBatchId());
        if (FERMENTING_STATUS.equals(ripeningStatus)) throw new WineBatchNotReadyException(wineBatchId.wineBatchId());
    }
}
