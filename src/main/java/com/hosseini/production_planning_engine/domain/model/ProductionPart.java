package com.hosseini.production_planning_engine.domain.model;

import lombok.Builder;

@Builder
public record ProductionPart(
        String partNo,
        String partName,
        String lineStation,
        String productionLineId,
        String sequenceCode,
        String warehouseAddress,
        double quantityPer,
        double packingFactor,
        double currentInventory,
        double lineCapacity
) {}