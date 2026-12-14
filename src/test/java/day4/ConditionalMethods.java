package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ConditionalMethods {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement header = driver.findElement(By.xpath("//a[text()='Data Entry Form']"));
        if (header.isDisplayed()) System.out.println("header is displayed");
        else System.out.println("header is not displayed");
        WebElement startBtn= driver.findElement(By.xpath("//button[@name='start' or @name='stop']"));
        if (startBtn.isEnabled()) startBtn.click();
        WebElement femaleRdBtn= driver.findElement(By.xpath("//input[@id='female']"));
        System.out.println("Before selection");
        System.out.println(femaleRdBtn.isSelected());

        System.out.println("After selection");
        femaleRdBtn.click();
        System.out.println(femaleRdBtn.isSelected());

    }
}
