package com.hosseini.production_planning_engine.infrastructure.interfaces;

import com.hosseini.production_planning_engine.domain.model.PlanningResult;

import java.io.IOException;
import java.util.List;

public interface PlanningWriter {
    public byte[] write(List<PlanningResult> results) throws IOException;

}
