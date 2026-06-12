package com.hosseini.production_planning_engine.domain;

import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class InventorySimulator {

    public Map<String, Double> initialize(List<ProductionPart> parts) {

        return parts.stream()
                .collect(Collectors.toMap(
                        ProductionPart::partNo,
                        ProductionPart::currentInventory
                ));
    }

    public void decreaseInventory(Map<String, Double> inventory,
                                  List<ProductionPart> parts,double productionRate) {

        for (ProductionPart part : parts) {

            inventory.computeIfPresent(
                    part.partNo(),
                    (k, v) -> Math.max(0, v - part.quantityPer()*productionRate)
            );
        }
    }
}
