package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TableAssignment {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        int numberOfPages=driver.findElements(By.xpath("//ul[@id='pagination']//a")).size();
        int numberTableCols=driver.findElements(By.xpath("//table[@id='productTable']//tr//th")).size();
        for (int page=1;page<=numberOfPages;page++){
            if(page>1) {
                driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='" + page + "']")).click();
            }
            int numberTableRows=driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr")).size();
            for (int row=1;row<=numberTableRows;row++){
                String data= driver.findElement(By.xpath("//table[@id='productTable']//tr["+row+"]//td[3]")).getText().replace("$","");
                double price=Double.parseDouble(data);
                if (price<15) {
                    String productName=driver.findElement(By.xpath("//table[@id='productTable']//tr["+row+"]//td[2]")).getText();
                    System.out.println(productName);
                    driver.findElement(By.xpath("//table[@id='productTable']//tr["+row+"]//td[4]/input")).click();
                }
            }
        }
    }
}
