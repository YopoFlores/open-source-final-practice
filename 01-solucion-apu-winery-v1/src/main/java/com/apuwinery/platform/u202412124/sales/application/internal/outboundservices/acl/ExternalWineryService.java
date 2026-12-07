package com.apuwinery.platform.u202412124.sales.application.internal.outboundservices.acl;

import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotFoundException;
import com.apuwinery.platform.u202412124.sales.domain.exceptions.WineBatchNotReadyException;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;
import com.apuwinery.platform.u202412124.winery.interfaces.acl.WineryContextFacade;
import org.springframework.stereotype.Service;

/**
 * Anti-Corruption Layer between the sales and winery bounded contexts.
 * It translates the winery ripening status into sales domain exceptions.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class ExternalWineryService {

    private static final String FERMENTING_STATUS = "FERMENTING";

    private final WineryContextFacade wineryContextFacade;

    /**
     * Creates the outbound service.
     *
     * @param wineryContextFacade the winery context facade
     */
    public ExternalWineryService(WineryContextFacade wineryContextFacade) {
        this.wineryContextFacade = wineryContextFacade;
    }

    /**
     * Validates that the wine batch exists and is ready (not FERMENTING).
     *
     * @param wineBatchId the wine batch identifier
     * @throws WineBatchNotFoundException when the batch does not exist
     * @throws WineBatchNotReadyException when the batch ripening status is FERMENTING
     */
    public void validateWineBatchIsReadyForOrders(WineBatchId wineBatchId) {
        var ripeningStatus = wineryContextFacade.fetchRipeningStatusByWineBatchId(wineBatchId.value())
                .orElseThrow(() -> new WineBatchNotFoundException(wineBatchId.value()));
        if (FERMENTING_STATUS.equals(ripeningStatus))
            throw new WineBatchNotReadyException(wineBatchId.value());
    }
}
