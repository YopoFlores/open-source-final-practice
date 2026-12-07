package com.apuwinery.platform.u202412124.winery.application.internal.queryservices;

import com.apuwinery.platform.u202412124.winery.application.queries.GetAllWineBatchesQuery;
import com.apuwinery.platform.u202412124.winery.application.queries.GetWineBatchByIdQuery;
import com.apuwinery.platform.u202412124.winery.application.queryservices.WineBatchQueryService;
import com.apuwinery.platform.u202412124.winery.domain.model.aggregates.WineBatch;
import com.apuwinery.platform.u202412124.winery.domain.repositories.WineBatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of {@link WineBatchQueryService}.
 *
 * @author Juan Diego Flores Rios
 */
@Service
public class WineBatchQueryServiceImpl implements WineBatchQueryService {

    private final WineBatchRepository wineBatchRepository;

    /**
     * Creates the query service.
     *
     * @param wineBatchRepository the wine batch repository
     */
    public WineBatchQueryServiceImpl(WineBatchRepository wineBatchRepository) {
        this.wineBatchRepository = wineBatchRepository;
    }

    @Override
    public List<WineBatch> handle(GetAllWineBatchesQuery query) {
        return wineBatchRepository.findAll();
    }

    @Override
    public Optional<WineBatch> handle(GetWineBatchByIdQuery query) {
        return wineBatchRepository.findById(query.wineBatchId());
    }
}
