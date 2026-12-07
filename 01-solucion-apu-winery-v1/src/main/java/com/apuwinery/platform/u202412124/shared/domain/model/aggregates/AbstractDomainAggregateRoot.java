package com.apuwinery.platform.u202412124.shared.domain.model.aggregates;

import org.springframework.data.domain.AbstractAggregateRoot;

import java.util.Collection;

/**
 * Base class for every domain aggregate root.
 * <p>
 * It is free of persistence annotations and only adds the ability to register domain events
 * that the application layer publishes once the aggregate has been persisted.
 * </p>
 *
 * @param <T> the concrete aggregate root type
 * @author Juan Diego Flores Rios
 */
public abstract class AbstractDomainAggregateRoot<T extends AbstractDomainAggregateRoot<T>>
        extends AbstractAggregateRoot<T> {

    /**
     * Registers a domain event to be published after the aggregate is saved.
     *
     * @param event the domain event
     */
    protected void registerDomainEvent(Object event) {
        super.registerEvent(event);
    }

    /**
     * Returns the domain events registered by this aggregate.
     *
     * @return the pending domain events
     */
    @Override
    public Collection<Object> domainEvents() {
        return super.domainEvents();
    }

    /**
     * Clears the registered domain events once they have been published.
     */
    @Override
    public void clearDomainEvents() {
        super.clearDomainEvents();
    }
}
