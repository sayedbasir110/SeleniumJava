package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static day13.Test1.takingScreenShot;

public class HeadlessTesting {
    static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        // not to see (chrome is controlled by test automation software)
        // options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//a[normalize-space()='Udemy Courses']")).click();
        String actualPageHeader = driver.findElement(By.xpath("//h2[normalize-space()='Udemy Courses']")).getText();
        String expectedPageHeader = "Udemy Course";
        if (actualPageHeader.equals(expectedPageHeader)) System.out.println("TestPassed!");
        else {
            System.out.println("Test Failed");
            takingScreenShot(driver);

        }

        //driver.quit();
    }
}
