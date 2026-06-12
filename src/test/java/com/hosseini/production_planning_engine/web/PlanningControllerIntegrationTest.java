package com.hosseini.production_planning_engine.web;


import com.hosseini.production_planning_engine.application.PlanningApplicationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PlanningController.class)
class PlanningControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PlanningApplicationService planningApplicationService;

    @Test
    @DisplayName("درخواست ارسال فایل باید کد ۲۰ historical و فایل اکسل برگرداند")
    void generatePlan_ApiTest() throws Exception {

        MockMultipartFile file = new MockMultipartFile("file", "data.xlsx",
                MediaType.MULTIPART_FORM_DATA_VALUE, "dummy content".getBytes());

        byte[] mockExcelOutput = new byte[]{1, 2, 3};
        when(planningApplicationService.generatePlan(any(), anyDouble(), anyInt()))
                .thenReturn(mockExcelOutput);


        mockMvc.perform(multipart("/api/planning/plan")
                        .file(file)
                        .param("productionRate", "10.5")
                        .param("workHours", "8"))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", "attachment; filename=plan.xlsx"))
                .andExpect(header().string("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
    }
}