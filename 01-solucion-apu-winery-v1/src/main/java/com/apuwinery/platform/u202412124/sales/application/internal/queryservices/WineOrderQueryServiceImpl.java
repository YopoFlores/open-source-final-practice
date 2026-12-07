package com.apuwinery.platform.u202412124.sales.application.internal.queryservices;

import com.apuwinery.platform.u202412124.sales.application.queries.GetWineOrderByIdQuery;
import com.apuwinery.platform.u202412124.sales.application.queryservices.WineOrderQueryService;
import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.domain.repositories.WineOrderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of {@link WineOrderQueryService}.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineOrderQueryServiceImpl implements WineOrderQueryService {

    private final WineOrderRepository wineOrderRepository;

    /**
     * Creates the query service.
     *
     * @param wineOrderRepository the wine order repository
     */
    public WineOrderQueryServiceImpl(WineOrderRepository wineOrderRepository) {
        this.wineOrderRepository = wineOrderRepository;
    }

    @Override
    public Optional<WineOrder> handle(GetWineOrderByIdQuery query) {
        return wineOrderRepository.findById(query.wineOrderId());
    }
}
