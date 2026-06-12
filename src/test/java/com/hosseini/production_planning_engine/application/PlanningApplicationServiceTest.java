package com.hosseini.production_planning_engine.application;


import com.hosseini.production_planning_engine.domain.PlanningService;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningReader;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningWriter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
class PlanningApplicationServiceTest {

    @Mock private PlanningReader reader;

    @Mock private PlanningWriter writer;
    @Mock private PlanningService planningService;

    @InjectMocks
    private PlanningApplicationService applicationService;

    @Test
    @DisplayName("اگر فایل خالی باشد باید استثنا پرتاب کند")
    void validateInputs_EmptyFile_ThrowsException() {
        MockMultipartFile emptyFile = new MockMultipartFile("file", new byte[0]);

        assertThatThrownBy(() -> applicationService.generatePlan(emptyFile, 10.0, 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Uploaded file is empty");
    }

    @Test
    @DisplayName("اگر نرخ تولید منفی باشد باید استثنا پرتاب کند")
    void validateInputs_InvalidRate_ThrowsException() {
        MockMultipartFile file = new MockMultipartFile("file", "test.xlsx", null, "content".getBytes());

        assertThatThrownBy(() -> applicationService.generatePlan(file, -5.0, 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Production rate must be positive");
    }
}
