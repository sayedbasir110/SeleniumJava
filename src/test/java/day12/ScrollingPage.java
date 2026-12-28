package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollingPage {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        //ChromeDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // 1) scroll page by pixel
        //js.executeScript("window.scrollBy(0,1500)");

        // 2) scroll page till an element is visible
        WebElement pointMeElement= driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
        //js.executeScript("arguments[0].scrollIntoView()",pointMeElement);
        //System.out.println(js.executeScript("return window.pageYOffset")); //1179.199951171875

        // 3) scroll page till end of the page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

        Thread.sleep(3000);
        // 4) scroll page back to initial point
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");


    }
}
