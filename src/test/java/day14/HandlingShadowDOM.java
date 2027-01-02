package day14;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingShadowDOM {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        SearchContext shadow =driver.findElement(By.cssSelector("#shadow_host")).getShadowRoot();
        Thread.sleep(1000);
        shadow.findElement(By.cssSelector("input[type='text']")).sendKeys("Selenium");

        SearchContext outerShadow =driver.findElement(By.cssSelector("#shadow_host")).getShadowRoot();
        Thread.sleep(1000);
        SearchContext innerShadow= outerShadow.findElement(By.cssSelector("#nested_shadow_host")).getShadowRoot();
        Thread.sleep(1000);
        WebElement laptops= innerShadow.findElement(By.cssSelector("div:first-child > div:first-child"));
        System.out.println(laptops.getText());
    }

}
