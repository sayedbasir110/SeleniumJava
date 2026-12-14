package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class XpathLocator {
    static void main() {
        WebDriver driver=new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.xpath("//a[@data-test='nav-sign-in']")).click();
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("customer2@practicesoftwaretesting.com");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("welcome01");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        String actualHeader= driver.findElement(By.xpath("//h1[text()='My account']")).getText();
        String expectedHeader="My account";
        if (actualHeader.equals(expectedHeader)) System.out.println("Test Passed!");
        else System.out.println("Test failed");
        driver.quit();



    }
}
