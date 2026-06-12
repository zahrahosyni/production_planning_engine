package com.hosseini.production_planning_engine.domain.model;


import lombok.Builder;

@Builder
public record PlanningResult(
        String partNo,
        String partName,
        String lineStation,
        int feedingTime,
        String productionLineId,
        String sequenceCode,
        double calculatedQuantity,
        String warehouseAddress
) {}