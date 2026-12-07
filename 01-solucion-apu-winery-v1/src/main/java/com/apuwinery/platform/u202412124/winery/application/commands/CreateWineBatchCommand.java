package com.apuwinery.platform.u202412124.winery.application.commands;

import com.apuwinery.platform.u202412124.shared.domain.model.valueobjects.Metrics;
import com.apuwinery.platform.u202412124.winery.domain.model.valueobjects.BatchCode;

/**
 * Command to create a wine batch (used by the data seeding process).
 *
 * @param batchCode           the batch code
 * @param bottleEstimate      the bottle estimate
 * @param fermentationMetrics the fermentation metrics
 * @author Juan Diego Flores Rios
 */
public record CreateWineBatchCommand(BatchCode batchCode, Integer bottleEstimate, Metrics fermentationMetrics) { }
