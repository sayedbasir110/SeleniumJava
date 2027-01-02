package day15;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class WritingDynamicExcelFileUsingScanner {
    static void main() throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int numberOfRows=input.nextInt();
        System.out.print("Enter number of columns: ");
        int numberOfColumns=input.nextInt();

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("my data");

        for (int row=0;row<numberOfRows;row++){
            XSSFRow currentRow= sheet.createRow(row);
            for (int col=0;col<numberOfColumns;col++){
                XSSFCell cell= currentRow.createCell(col);
                System.out.print("Enter value for row "+(row+1)+" and column "+(col+1)+" : ");
                cell.setCellValue(input.next());
            }
        }

        FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\test data\\myFile2.xlsx");
        workbook.write(file);
        System.out.println("File created!");

        workbook.close();
        file.close();
    }
}
