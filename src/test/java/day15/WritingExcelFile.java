package day15;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingExcelFile {
    static void main() throws IOException {
        // workbook - sheet - row - cell
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Sheet1");
        //row1
        XSSFRow row1 = sheet.createRow(0);
        row1.createCell(0).setCellValue("Java");
        row1.createCell(1).setCellValue("Ahmad");
        row1.createCell(2).setCellValue("100");

        //row2
        XSSFRow row2 = sheet.createRow(1);
        row2.createCell(0).setCellValue("Selenium");
        row2.createCell(1).setCellValue("Maryam");
        row2.createCell(2).setCellValue("150");

        // row3
        XSSFRow row3= sheet.createRow(2);
        row3.createCell(0).setCellValue("SQL");
        row3.createCell(1).setCellValue("Ali");
        row3.createCell(2).setCellValue("200");

        sheet.createRow(8).createCell(8).setCellValue("Ali");

        FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\test data\\myExcelFile.xlsx");
        workbook.write(file);
        System.out.println("File created");
    }
}
