package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingStaticTable {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        // number of table rows
        int numberOfRows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        System.out.println("Number of table rows: "+numberOfRows);

        // number of table columns
        int numberOfColumns=driver.findElements(By.xpath("//table[@name='BookTable']//tr//th")).size();
        System.out.println("Number of table columns: "+numberOfColumns);

        // read data from a specific row nd column
        String cellData= driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]//td[1]")).getText();
        //System.out.printf(cellData);

        // read all data from a table
        /*
        for (int row=2;row<=numberOfRows;row++){
            for (int col=1;col<=numberOfColumns;col++){
                String data= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td["+col+"]")).getText();
                System.out.printf(data + "\t\t");
            }
            System.out.println();
        }

         */

        // return book names whose author is Mukesh
        for (int row=2;row<=numberOfRows;row++){
            String author= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[2]")).getText();
            if (author.equalsIgnoreCase("Mukesh")){
                String bookName= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText();
                System.out.println(bookName);
            }
        }

        // get total price of all books in table
        double total=0;
        for (int row=2;row<=numberOfRows;row++){
            String price= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[4]")).getText();
            total+=Integer.parseInt(price);
        }
        System.out.println("price total= "+total);

        driver.quit();
    }
}
