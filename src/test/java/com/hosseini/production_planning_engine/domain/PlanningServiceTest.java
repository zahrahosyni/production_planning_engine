package com.hosseini.production_planning_engine.domain;


import com.hosseini.production_planning_engine.domain.model.PlanningResult;
import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlanningServiceTest {

    @Mock private InventorySimulator inventorySimulator;
    @Mock private ProductionTriggerPolicy triggerPolicy;
    @Mock private QuantityCalculator quantityCalculator;
    @Mock private SequenceCodeGenerator sequenceGenerator;

    @InjectMocks
    private PlanningService planningService;

    private ProductionPart samplePart;

    @BeforeEach
    void setUp() {
        samplePart = ProductionPart.builder()
                .partNo("P1")
                .partName("Part 1")
                .lineStation("ST-1")
                .currentInventory(100.0)
                .build();
    }

    @Test
    @DisplayName("باید برنامه تولید را بر اساس شرط Trigger به درستی محاسبه کند")
    void calculatePlan_Success() {

        List<ProductionPart> parts = List.of(samplePart);
        Map<String, Double> mockInventory = new HashMap<>();
        mockInventory.put("P1", 50.0);

        when(inventorySimulator.initialize(parts)).thenReturn(mockInventory);
        when(triggerPolicy.shouldTrigger(eq(samplePart), anyDouble())).thenReturn(true);
        when(quantityCalculator.calculate(any(), anyDouble(), anyDouble())).thenReturn(10);
        when(sequenceGenerator.generate(any(), anyInt())).thenReturn("SEQ-1");

        List<PlanningResult> results = planningService.calculatePlan(parts, 10.0, 1);


        assertThat(results).hasSize(1);
        assertThat(results.getFirst().feedingTime()).isEqualTo(8); // 7 (Shift Start) + 1
        verify(inventorySimulator, times(1)).decreaseInventory(anyMap(), anyList(), anyDouble());
    }
}