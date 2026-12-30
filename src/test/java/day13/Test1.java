package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.lang.classfile.attribute.SourceDebugExtensionAttribute;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Test1 {
    static void takingScreenShot(WebDriver driver){
        TakesScreenshot ts=(TakesScreenshot) driver;
        File screenShotFile= new File(System.getProperty("user.dir")+"\\screenshots\\test1.png");
        ts.getScreenshotAs(OutputType.FILE).renameTo(screenShotFile);
        System.out.println("ScreenShot captured at: "+screenShotFile.getAbsolutePath());
    }
    static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        File file= new File("C:\\Users\\basir\\Desktop\\Ali\\Java Project\\SeleniumJava\\crx\\AdBlock.crx");
        options.addExtensions(file);
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//a[normalize-space()='Udemy Courses']")).click();
        String actualPageHeader=driver.findElement(By.xpath("//h2[normalize-space()='Udemy Courses']")).getText();
        String expectedPageHeader= "Udemy Course";
        if (actualPageHeader.equals(expectedPageHeader)) System.out.println("TestPassed!");
        else {
            System.out.println("Test Failed");
            takingScreenShot(driver);
         }



        //driver.quit();
    }
}
