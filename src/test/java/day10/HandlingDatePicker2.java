package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Month;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;

public class HandlingDatePicker2 {
    static int monthConverter(String month){
        HashMap<String,Integer> monthMap= new HashMap<>();
        monthMap.put("January",1);
        monthMap.put("February",2);
        monthMap.put("March",3);
        monthMap.put("April",4);
        monthMap.put("May",5);
        monthMap.put("June",6);
        monthMap.put("July",7);
        monthMap.put("August",8);
        monthMap.put("September",9);
        monthMap.put("October",10);
        monthMap.put("November",11);
        monthMap.put("December",12);
        if (monthMap.get(month)==null) System.out.println("Invalid month");
        return monthMap.get(month);
    }
    static void setDate(WebDriver driver,String targetYear, String targetMonth, String targetDate){
        String currentMonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
        String currentYear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
        YearMonth target = YearMonth.of(Integer.parseInt(targetYear),monthConverter(targetMonth));
        YearMonth current= YearMonth.of(Integer.parseInt(currentYear),monthConverter(currentMonth));
        while (!current.equals(target)){
            if (current.isBefore(target)){
                driver.findElement(By.xpath("//span[text()='Next']")).click();
                current=current.plusMonths(1);
            }
            else {
                driver.findElement(By.xpath("//span[text()='Prev']")).click();
                current=current.minusMonths(1);
            }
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

        String targetMonth="September";
        String targetYear="1999";
        String targetDate="1";
        setDate(driver,targetYear,targetMonth,targetDate);



    }
}
