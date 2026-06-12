package com.hosseini.production_planning_engine.application;

import com.hosseini.production_planning_engine.domain.PlanningService;
import com.hosseini.production_planning_engine.domain.model.PlanningResult;
import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import com.hosseini.production_planning_engine.exception.ExcelProcessingException;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningReader;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanningApplicationService {

    private final PlanningReader reader;
    private final PlanningWriter writer;
    private final PlanningService planningService;

    public byte[] generatePlan(MultipartFile file,
                               double productionRate,
                               int workHours) {

        validateInputs(file, productionRate, workHours);

        try {
            List<ProductionPart> parts = reader.read(file);

            List<PlanningResult> results =
                    planningService.calculatePlan(
                            parts,
                            productionRate,
                            workHours
                    );

            return writer.write(results);

        } catch (IOException e) {
            throw new ExcelProcessingException("Error processing Excel file", e);
        }
    }

    private void validateInputs(MultipartFile file,
                                double productionRate,
                                int workHours) {

        if (file == null || file.isEmpty())
            throw new IllegalArgumentException("Uploaded file is empty");

        if (productionRate <= 0)
            throw new IllegalArgumentException("Production rate must be positive");

        if (workHours <= 0)
            throw new IllegalArgumentException("Work hours must be positive");
    }
    // TODO: I should implement a file size limit check here to prevent memory issues with very large excels.
}
