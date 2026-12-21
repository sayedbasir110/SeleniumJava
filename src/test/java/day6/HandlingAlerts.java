package day6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingAlerts {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
        // normal alert
        Alert alert= driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();

        // confirmation alerts
        driver.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
        System.out.println(alert.getText());
        //alert.accept(); // conforming the alert
        alert.dismiss(); // canceling the alert

        //prompt alert
        driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
        alert.sendKeys("Ali");
        alert.accept();

    }
}
