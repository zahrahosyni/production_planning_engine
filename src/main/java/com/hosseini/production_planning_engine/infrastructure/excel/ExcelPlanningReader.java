package com.hosseini.production_planning_engine.infrastructure.excel;

import com.hosseini.production_planning_engine.domain.model.ProductionPart;
import com.hosseini.production_planning_engine.infrastructure.interfaces.PlanningReader;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Infrastructure implementation for reading production data from Excel files.
 * Supports flexible header naming (case-insensitive and space-insensitive).
 */
@Component
public class ExcelPlanningReader implements PlanningReader {

    @Override
    public List<ProductionPart> read(MultipartFile file) throws IOException {
        List<ProductionPart> parts = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);


            Map<String, Integer> headerMap = createHeaderMap(sheet.getRow(0));

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || isRowEmpty(row)) continue;

                parts.add(buildPartFromRow(row, headerMap));
            }
        }
        return parts;
    }

    /**
     * Creates a mapping of header names to column indices.
     * Logic: Normalizes headers by removing spaces and converting to lowercase
     * to prevent errors caused by manual user entry in Excel.
     */
    private Map<String, Integer> createHeaderMap(Row headerRow) {
        Map<String, Integer> headerMap = new HashMap<>();
        if (headerRow != null) {
            for (Cell cell : headerRow) {
                headerMap.put(cell.getStringCellValue().trim().toLowerCase(), cell.getColumnIndex());
                headerMap.put(cell.getStringCellValue().replace(" ", "").toLowerCase(), cell.getColumnIndex());
            }
        }
        return headerMap;
    }


    private ProductionPart buildPartFromRow(Row row, Map<String, Integer> headers) {
        return ProductionPart.builder()
                .partNo(readString(row, getIndex(headers, "part no", "partno")))
                .quantityPer(readDouble(row, getIndex(headers, "quantity per", "quantityper")))
                .lineStation(readString(row, getIndex(headers, "line station", "linestation")))
                .packingFactor(readDouble(row, getIndex(headers, "packing factor", "packingfactor")))
                .currentInventory(readDouble(row, getIndex(headers, "current inventory", "currentinventory")))
                .lineCapacity(readDouble(row, getIndex(headers, "line capacity", "linecapacity")))
                .productionLineId(readString(row, getIndex(headers, "production line id", "productionlineid")))
                .sequenceCode(readString(row, getIndex(headers, "sequence code", "sequencecode")))
                .partName(readString(row, getIndex(headers, "part name", "partname")))
                .warehouseAddress(readString(row, getIndex(headers, "warehouse address", "warehouseaddress")))
                .build();
    }

    private Integer getIndex(Map<String, Integer> headers, String withSpace, String withoutSpace) {
        if (headers.containsKey(withSpace)) return headers.get(withSpace);
        if (headers.containsKey(withoutSpace)) return headers.get(withoutSpace);
        return null;
    }

    private String readString(Row row, Integer index) {
        if (index == null) return "";
        Cell cell = row.getCell(index);

        if (cell == null) return "";

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> String.valueOf((long) cell.getNumericCellValue());
            default -> "";
        };
    }

    private double readDouble(Row row, Integer index) {
        if (index == null) return 0;
        Cell cell = row.getCell(index);
        if (cell == null) return 0;

        return switch (cell.getCellType()) {
            case NUMERIC -> cell.getNumericCellValue();
            case STRING -> {
                try {
                    yield Double.parseDouble(cell.getStringCellValue());
                } catch (Exception e) {
                    yield 0.0;
                }
            }
            default -> 0;
        };
    }

    private boolean isRowEmpty(Row row) {
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK) return false;
        }
        return true;
    }
    // TODO: I will implement a custom cell validator to catch data type errors before the calculation starts.
}