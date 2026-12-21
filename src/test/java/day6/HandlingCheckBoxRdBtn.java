package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandlingCheckBoxRdBtn {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//input[@class='form-check-input' and @id='male']")).click();
        //driver.findElement(By.xpath("//input[@class='form-check-input' and @id='female']")).click();
        boolean isFemaleSelected= driver.findElement(By.xpath("//input[@class='form-check-input' and @id='female']")).isSelected();
        System.out.println(isFemaleSelected);
        //driver.findElement(By.xpath("//input[@id='sunday']")).click();

        // selecting all days
        List<WebElement> days=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        //for (WebElement day:days){
        //   day.click();
        //}

        // selecting weekdays
        for (int i=1;i<=5;i++){
            days.get(i).click();
        }
    }
}
