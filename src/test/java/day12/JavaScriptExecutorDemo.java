package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JavaScriptExecutorDemo {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //ChromeDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        // create js object reference
        JavascriptExecutor js= (JavascriptExecutor) driver;
        // JavascriptExecutor js=driver;
        WebElement nameInput= driver.findElement(By.xpath("//input[@id='name']"));
        WebElement emailInput= driver.findElement(By.xpath("//input[@id='email']"));
        WebElement startBtn= driver.findElement(By.xpath("//button[normalize-space()='START']"));



        // alternative to .sendKeys() --> arguments[0].setAttribute('attributeName','attributeNewValue')
        js.executeScript("arguments[0].setAttribute('value','Ali')",nameInput);
        js.executeScript("arguments[0].setAttribute('value','ali@gmail.com')",emailInput);

        // alternative to .click() --> arguments[0].click()
        js.executeScript("arguments[0].click()",startBtn);

    }
}
