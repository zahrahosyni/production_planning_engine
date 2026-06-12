package com.hosseini.production_planning_engine.domain;

import com.hosseini.production_planning_engine.domain.model.PlanningResult;
import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* Core domain service responsible for simulating production planning.
It simulates factory operations hour-by-hour to predict inventory depletion
and trigger replenishment orders.
*/
@Service
@RequiredArgsConstructor
public class PlanningService {

    private final InventorySimulator inventorySimulator;
    private final ProductionTriggerPolicy triggerPolicy;
    private final QuantityCalculator quantityCalculator;
    private final SequenceCodeGenerator sequenceGenerator;
    private static final int SHIFT_START_HOUR = 7;// Factory production starts at 07:00 AM


    /**
     * Calculates the production plan by simulating inventory levels.
     *
     * @param parts          List of parts to be planned
     * @param productionRate Units produced per hour
     * @param workHours      Total duration of the shift in hours
     * @return A sorted list of planning results based on feeding time
     */
    public List<PlanningResult> calculatePlan(List<ProductionPart> parts,
                                              double productionRate,
                                              int workHours) {

        List<PlanningResult> results = new ArrayList<>();

        Map<String, Double> inventoryState = inventorySimulator.initialize(parts);

        for (int hour = 1; hour <= workHours; hour++) {

            inventorySimulator.decreaseInventory(inventoryState, parts, productionRate);

            for (ProductionPart part : parts) {

                double inventory = inventoryState.get(part.partNo());

                if (triggerPolicy.shouldTrigger(part, inventory)) {

                    int quantity = quantityCalculator.calculate(part, inventory, productionRate);

                    String sequenceCode =
                            sequenceGenerator.generate(part, hour);
                    int feedingTime = hour + SHIFT_START_HOUR;
                    results.add(
                            PlanningResult.builder()
                                    .partNo(part.partNo())
                                    .partName(part.partName())
                                    .calculatedQuantity(quantity)
                                    .lineStation(part.lineStation())
                                    .feedingTime(feedingTime)
                                    .productionLineId(part.productionLineId())
                                    .warehouseAddress(part.warehouseAddress())
                                    .sequenceCode(sequenceCode)
                                    .build()
                    );
                }
            }
        }

        return results.stream()
                .sorted(Comparator.comparing(PlanningResult::feedingTime))
                .toList();
    }
}
