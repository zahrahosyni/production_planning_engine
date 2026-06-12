package com.hosseini.production_planning_engine.infrastructure.excel;

import com.hosseini.production_planning_engine.domain.model.PlanningResult;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExcelPlanningWriter implements PlanningWriter {

    private static final String[] HEADERS = {
            "Part No", "Part Name", "Calculated Quantity", "Line Station",
            "Feeding Time", "Production Line ID", "Warehouse Address", "Sequence Code"
    };

    @Override
    public byte[] write(List<PlanningResult> results) throws IOException {
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Production Plan");

            createHeader(sheet);
            fillData(sheet, results);
            for (int i = 0; i < HEADERS.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    private void createHeader(Sheet sheet) {
        Row headerRow = sheet.createRow(0);

        CellStyle headerStyle = sheet.getWorkbook().createCellStyle();
        Font font = sheet.getWorkbook().createFont();
        font.setBold(true);
        headerStyle.setFont(font);

        for (int i = 0; i < HEADERS.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(HEADERS[i]);
            cell.setCellStyle(headerStyle);
        }
    }

    private void fillData(Sheet sheet, List<PlanningResult> results) {
        int rowIndex = 1;
        for (PlanningResult r : results) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(r.partNo());
            row.createCell(1).setCellValue(r.partName());
            row.createCell(2).setCellValue(r.calculatedQuantity());
            row.createCell(3).setCellValue(r.lineStation());
            row.createCell(4).setCellValue(r.feedingTime());
            row.createCell(5).setCellValue(r.productionLineId());
            row.createCell(6).setCellValue(r.warehouseAddress());
            row.createCell(7).setCellValue(r.sequenceCode());
        }
    }
}