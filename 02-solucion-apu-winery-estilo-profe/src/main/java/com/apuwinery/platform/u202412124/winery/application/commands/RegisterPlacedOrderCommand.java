package com.apuwinery.platform.u202412124.winery.application.commands;

/**
 * Command to register a placed order on a wine batch.
 *
 * @param wineBatchId The wine batch identifier. Cannot be null or less than 1.
 * @param orderId     The placed order identifier. Cannot be null or less than 1.
 * @param critical    Whether the order priority is CRITICAL.
 * @author Juan Diego Flores Rios
 */
public record RegisterPlacedOrderCommand(Long wineBatchId, Long orderId, boolean critical) {
    /**
     * Compact constructor for RegisterPlacedOrderCommand.
     *
     * @throws IllegalArgumentException if wineBatchId or orderId is null or less than 1.
     */
    public RegisterPlacedOrderCommand {
        if (wineBatchId == null || wineBatchId < 1)
            throw new IllegalArgumentException("Wine batch id cannot be null or less than 1");
        if (orderId == null || orderId < 1)
            throw new IllegalArgumentException("Order id cannot be null or less than 1");
    }
}
