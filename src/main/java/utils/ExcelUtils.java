package utils;

import java.io.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    static String path = System.getProperty("user.dir")
            + "/src/test/resources/TestData.xlsx";

    public static Object[][] getTestData(String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][cols - 1];

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                data[i - 1][j - 1] =
                        sheet.getRow(i).getCell(j).getStringCellValue();
            }
        }
        wb.close();
        return data;
    }

    public static void updateStatus(int rowNum, String status) throws Exception {

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = new XSSFWorkbook(fis);
        fis.close(); // ⭐ VERY IMPORTANT — release file lock

        Sheet sheet = wb.getSheet("TestData");

        Row row = sheet.getRow(rowNum);
        if (row == null) {
            row = sheet.createRow(rowNum);
        }

        Cell cell = row.getCell(5);
        if (cell == null) {
            cell = row.createCell(5);
        }

        cell.setCellValue(status);

        FileOutputStream fos = new FileOutputStream(path);
        wb.write(fos);
        fos.close(); // ⭐ important
        wb.close();
    }
}