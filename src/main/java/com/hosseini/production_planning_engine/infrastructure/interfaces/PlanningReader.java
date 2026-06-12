package com.hosseini.production_planning_engine.infrastructure.interfaces;


import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

public interface PlanningReader {
    List<ProductionPart> read(MultipartFile file) throws IOException;
}