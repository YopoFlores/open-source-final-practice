package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.domain.repositories.WineOrderRepository;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.assemblers.WineOrderPersistenceAssembler;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.repositories.WineOrderPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter implementing the {@link WineOrderRepository} domain port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class WineOrderRepositoryImpl implements WineOrderRepository {

    private final WineOrderPersistenceRepository wineOrderPersistenceRepository;

    /**
     * Creates the adapter.
     *
     * @param wineOrderPersistenceRepository the Spring Data repository
     */
    public WineOrderRepositoryImpl(WineOrderPersistenceRepository wineOrderPersistenceRepository) {
        this.wineOrderPersistenceRepository = wineOrderPersistenceRepository;
    }

    @Override
    public WineOrder save(WineOrder wineOrder) {
        var saved = wineOrderPersistenceRepository.save(
                WineOrderPersistenceAssembler.toPersistenceFromDomain(wineOrder));
        return WineOrderPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public Optional<WineOrder> findById(Long id) {
        return wineOrderPersistenceRepository.findById(id)
                .map(WineOrderPersistenceAssembler::toDomainFromPersistence);
    }
}
