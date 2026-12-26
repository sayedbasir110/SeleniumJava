package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HandlingDatePicker {
    public static void selectPastDate(WebDriver driver,String targetMonth,String targetYear, String targetDate){
        while (true){
            // reading current month and year from calendar
            String currentMonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currentMonth.equals(targetMonth) && currentYear.equals(targetYear)) break;
            driver.findElement(By.xpath("//span[text()='Prev']")).click();
        }

        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody//td/a"));
        for (WebElement date:dates){
            if (date.getText().equals(targetDate)) date.click();
        }

    }
    public static void selectFutureDate(WebDriver driver,String targetMonth,String targetYear, String targetDate){
        while (true){
            // reading current month and year from calendar
            String currentMonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            if (currentMonth.equals(targetMonth) && currentYear.equals(targetYear)) break;
            driver.findElement(By.xpath("//span[text()='Next']")).click();
        }

        List<WebElement> dates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody//td/a"));
        for (WebElement date:dates){
            if (date.getText().equals(targetDate)) date.click();
        }

    }
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        // sending date through sendKeys
        //driver.findElement(By.xpath("//*[@id='datepicker']")).sendKeys("02/21/2020");
        driver.findElement(By.xpath("//*[@id='datepicker']")).click();

        String targetMonth="July";
        String targetYear="2020";
        String targetDate="31";
        //selectFutureDate(driver,targetMonth,targetYear,targetDate);
        selectPastDate(driver,targetMonth,targetYear,targetDate);



    }
}
