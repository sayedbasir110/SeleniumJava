package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandlingFrames {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://ui.vision/demo/webtest/frames/");
        driver.manage().window().maximize();
        // frame1 webElement
        WebElement frame1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        //switching to frame1
        driver.switchTo().frame(frame1);
        driver.findElement(By.xpath(" //input[@name='mytext1']")).sendKeys("java");
        //switch back to parent frame
        //driver.switchTo().parentFrame(); //
        //switch to main page
        driver.switchTo().defaultContent();
        WebElement frame2= driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        // switching to frame2
        driver.switchTo().frame(frame2);
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Selenium");

        driver.switchTo().parentFrame();
        WebElement frame3= driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("SQL");
        driver.switchTo().frame(0);
        driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
        driver.switchTo().parentFrame();
        WebElement inputBox= driver.findElement(By.xpath("//input[@name='mytext3']"));
        inputBox.clear();
        inputBox.sendKeys("Cucumber");

    }
}
