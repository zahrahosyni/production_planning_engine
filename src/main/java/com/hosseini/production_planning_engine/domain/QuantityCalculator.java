package com.hosseini.production_planning_engine.domain;

import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.springframework.stereotype.Component;

@Component
public class QuantityCalculator {

    public int calculate(ProductionPart part,
                         double inventory,
                         double productionRate) {

        double deficit = part.lineCapacity() - inventory;

        double raw = deficit / part.packingFactor();

        if (raw <= 0)
            return 0;

        return (int) Math.ceil(raw * productionRate);
    }
    // TODO: Consider adding 'Waste Percentage' to the formula for more accurate production planning.
}
