package day13;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class TakingScreenShot {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //ChromeDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='50%'");
        Thread.sleep(1000);

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourcefile= screenshot.getScreenshotAs(OutputType.FILE);
        File screenShotFile= new File(System.getProperty("user.dir")+"\\screenshots\\page.png");
        sourcefile.renameTo(screenShotFile);

        WebElement header= driver.findElement(By.xpath("//h1[normalize-space()='Automation Testing Practice']"));
        File elementScreenShot=new File("C:\\Users\\basir\\Desktop\\element.png");
        header.getScreenshotAs(OutputType.FILE).renameTo(elementScreenShot);

        driver.quit();
    }
}
