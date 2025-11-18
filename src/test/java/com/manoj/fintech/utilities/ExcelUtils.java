package com.manoj.fintech.utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static Object[][] getTableArray(String filePath, String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);

        int totalRows = sheet.getPhysicalNumberOfRows();
        Row headerRow = sheet.getRow(0);
        int totalCols = headerRow.getLastCellNum();

        List<Object[]> dataList = new ArrayList<>();

        for (int i = 1; i < totalRows; i++) {

            Row row = sheet.getRow(i);
            if (row == null) continue;

            Object[] rowData = new Object[totalCols];

            for (int j = 0; j < totalCols; j++) {

                Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

                switch (cell.getCellType()) {

                    case STRING:
                        rowData[j] = cell.getStringCellValue().trim();
                        break;

                    case NUMERIC:
                        double numericValue = cell.getNumericCellValue();
                        if (numericValue == (long) numericValue) {
                            rowData[j] = String.valueOf((long) numericValue);
                        } else {
                            rowData[j] = String.valueOf(numericValue);
                        }
                        break;

                    case BOOLEAN:
                        rowData[j] = String.valueOf(cell.getBooleanCellValue());
                        break;

                    case BLANK:
                        rowData[j] = "";
                        break;

                    default:
                        rowData[j] = cell.toString().trim();
                }
            }
            dataList.add(rowData);
        }

        workbook.close();
        fis.close();

        Object[][] finalArray = new Object[dataList.size()][];
        return dataList.toArray(finalArray);
    }

    // Wrapper so you can call getData()
    public static Object[][] getData(String filePath, String sheetName) {
        try {
            return getTableArray(filePath, sheetName);
        } catch (Exception e) {
            throw new RuntimeException("Excel read error: " + e.getMessage());
        }
    }
}
