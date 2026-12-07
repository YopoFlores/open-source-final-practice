package com.apuwinery.platform.u202412124.winery.application.commands;

/**
 * Command to register a placed order on a wine batch.
 *
 * @param wineBatchId the wine batch identifier
 * @param orderId     the placed order identifier
 * @param critical    whether the order priority is CRITICAL
 * @author Juan Diego Flores Rios
 */
public record RegisterOrderPlacementCommand(Long wineBatchId, Long orderId, boolean critical) { }
