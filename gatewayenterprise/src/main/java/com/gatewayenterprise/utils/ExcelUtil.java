package com.gatewayenterprise.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.gatewayenterprise.constants.FrameworkConstants;

public final class ExcelUtil {

    private ExcelUtil() {
    }

    // ============================================================
    // GET WORKBOOK
    // ============================================================

    private static Workbook getWorkbook(String fileName) {

        String filePath =
                FrameworkConstants.TESTDATA_PATH + fileName;

        try {

            FileInputStream fis =
                    new FileInputStream(filePath);

            return new XSSFWorkbook(fis);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to open Excel file: " + filePath,
                    e
            );
        }
    }


    // ============================================================
    // GET ACTUAL ROW COUNT
    // ============================================================

    /*
     * Returns the last row containing actual data.
     *
     * This does NOT blindly use sheet.getLastRowNum()
     * because Excel may contain formatting/empty rows after
     * the actual test data.
     *
     * Row 0 = Header
     * Row 1 onwards = Test data
     */

    public static int getRowCount(
            String fileName,
            String sheetName) {

        try (Workbook workbook =
                     getWorkbook(fileName)) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            if (sheet == null) {

                throw new RuntimeException(
                        "Sheet not found: " + sheetName
                );
            }

            int lastActualRow = 0;

            DataFormatter formatter =
                    new DataFormatter();

            /*
             * Start from row 1 because row 0 is header.
             *
             * We use column 0 = ElementName as the
             * deciding column.
             */

            for (int rowNumber = 1;
                 rowNumber <= sheet.getLastRowNum();
                 rowNumber++) {

                Row row =
                        sheet.getRow(rowNumber);

                if (row == null) {
                    continue;
                }

                Cell elementNameCell =
                        row.getCell(0);

                if (elementNameCell == null) {
                    continue;
                }

                String elementName =
                        formatter
                                .formatCellValue(elementNameCell)
                                .trim();

                /*
                 * Only consider rows where ElementName
                 * actually contains data.
                 */

                if (!elementName.isEmpty()) {

                    lastActualRow = rowNumber;
                }
            }

            return lastActualRow;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to get actual row count from Excel sheet: "
                            + sheetName,
                    e
            );
        }
    }


    // ============================================================
    // GET CELL DATA
    // ============================================================

    public static String getCellData(
            String fileName,
            String sheetName,
            int rowNumber,
            int columnNumber) {

        try (Workbook workbook =
                     getWorkbook(fileName)) {

            Sheet sheet =
                    workbook.getSheet(sheetName);

            if (sheet == null) {

                throw new RuntimeException(
                        "Sheet not found: " + sheetName
                );
            }

            Row row =
                    sheet.getRow(rowNumber);

            if (row == null) {
                return "";
            }

            Cell cell =
                    row.getCell(columnNumber);

            if (cell == null) {
                return "";
            }

            DataFormatter formatter =
                    new DataFormatter();

            return formatter
                    .formatCellValue(cell)
                    .trim();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read Excel data. "
                            + "Sheet: " + sheetName
                            + ", Row: " + rowNumber
                            + ", Column: " + columnNumber,
                    e
            );
        }
    }
}