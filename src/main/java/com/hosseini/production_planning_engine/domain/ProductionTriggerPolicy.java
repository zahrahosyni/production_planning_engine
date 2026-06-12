package com.hosseini.production_planning_engine.domain;

import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.springframework.stereotype.Component;

@Component
public class ProductionTriggerPolicy {

    /**
     * Determines if a part needs a production order.
     * <p>
     * Business Rule: Trigger is activated when current simulated inventory
     * falls below the safety line capacity.
     */
    public boolean shouldTrigger(ProductionPart part, double inventory) {

        if (part.packingFactor() <= 0)
            return false;

        return inventory < part.lineCapacity();
    }
}
