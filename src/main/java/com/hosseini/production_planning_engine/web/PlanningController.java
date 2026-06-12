package com.hosseini.production_planning_engine.web;


import com.hosseini.production_planning_engine.application.PlanningApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/planning")
@Tag(name = "Production Planning")
public class PlanningController {

    private final PlanningApplicationService service;

    public PlanningController(PlanningApplicationService service) {
        this.service = service;
    }

    @PostMapping(value = "/plan", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<byte[]> generatePlan(
            @RequestParam("file") MultipartFile file,
            @RequestParam double productionRate,
            @RequestParam int workHours) throws IOException {

        byte[] excelContent = service.generatePlan(file, productionRate, workHours);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=plan.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excelContent);
    }
}