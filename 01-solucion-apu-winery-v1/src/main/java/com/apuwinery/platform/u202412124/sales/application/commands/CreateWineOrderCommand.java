package com.apuwinery.platform.u202412124.sales.application.commands;

import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.OrderPriority;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.SommelierNotes;
import com.apuwinery.platform.u202412124.sales.domain.model.valueobjects.WineBatchId;

import java.time.LocalDateTime;

/**
 * Command to place a new wine order.
 *
 * @param wineBatchId    the referenced wine batch
 * @param sommelierNotes the sommelier notes
 * @param orderPriority  the order priority
 * @param orderedAt      the order date and time
 * @author Juan Diego Flores Rios
 */
public record CreateWineOrderCommand(WineBatchId wineBatchId, SommelierNotes sommelierNotes,
                                     OrderPriority orderPriority, LocalDateTime orderedAt) { }
