package com.hosseini.production_planning_engine.domain;

import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.springframework.stereotype.Component;

@Component
public class SequenceCodeGenerator {

    public String generate(ProductionPart part, int hour) {

        return hour +
                "-" +
                part.lineStation() +
                "-" +
                part.partNo();
    }
}
