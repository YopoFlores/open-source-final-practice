package com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.repositories;

import com.apuwinery.platform.u202412124.sales.infrastructure.persistence.jpa.entities.WineOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link WineOrderPersistenceEntity}.
 *
 * @author Juan Diego Flores Rios
 */
@Repository
public interface WineOrderPersistenceRepository extends JpaRepository<WineOrderPersistenceEntity, Long> { }
