package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.adapters;

import com.apuwinery.platform.u202412124.sales.domain.model.aggregates.WineOrder;
import com.apuwinery.platform.u202412124.sales.domain.repositories.WineOrderRepository;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.assemblers.WineOrderPersistenceAssembler;
import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.repositories.WineOrderPersistenceRepository;
import com.apuwinery.platform.u202412124.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository adapter that bridges the wine order domain repository port with Spring Data JPA.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public class WineOrderRepositoryImpl implements WineOrderRepository {

    private final WineOrderPersistenceRepository wineOrderPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public WineOrderRepositoryImpl(
            WineOrderPersistenceRepository wineOrderPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.wineOrderPersistenceRepository = wineOrderPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<WineOrder> findById(Long id) {
        return wineOrderPersistenceRepository.findById(id).map(WineOrderPersistenceAssembler::toDomainFromPersistence);
    }

    /**
     * Saves a wine order. When the wine order is new, the {@code OrderPlacedEvent} is registered
     * and published once the generated identifier is available.
     *
     * @param wineOrder the wine order aggregate
     * @return the saved wine order
     */
    @Override
    public WineOrder save(WineOrder wineOrder) {
        boolean isNew = wineOrder.getId() == null;
        var savedEntity = wineOrderPersistenceRepository.save(WineOrderPersistenceAssembler.toPersistenceFromDomain(wineOrder));
        var savedWineOrder = WineOrderPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedWineOrder.onPlaced();
            domainEventPublisher.publishAndClearEvents(savedWineOrder);
        }
        return savedWineOrder;
    }
}
