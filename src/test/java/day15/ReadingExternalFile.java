package day15;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadingExternalFile {
    static void main() throws IOException {
        // reading a file - create an object of FileInputStream
        FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\test data\\testdata.xlsx");
        // workBook - sheet - row
        XSSFWorkbook workbook = new XSSFWorkbook(file); // workbook
        XSSFSheet sheet= workbook.getSheet("Data"); // sheet
        int numberOfRows= sheet.getLastRowNum(); // return total number of rows
        int numberOfColumns= sheet.getRow(0).getLastCellNum(); // return total number of cells in a row

        System.out.println("Total number of row: "+ numberOfRows);
        System.out.println("Total number of columns: "+ numberOfColumns);

        for (int row=0;row<=numberOfRows;row++){
            XSSFRow currentRow= sheet.getRow(row);
            for (int col=0;col<numberOfColumns;col++){
                XSSFCell cell= currentRow.getCell(col);
                System.out.print(cell+ "\t");
            }
            System.out.println();
        }
        workbook.close();
        file.close();


    }
}
