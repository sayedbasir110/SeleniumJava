package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.Key;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class KeyboardActions {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        Actions act=new Actions(driver);
        WebElement nameInput=driver.findElement(By.xpath("//input[@id='name']"));
        //act.click(nameInput).sendKeys("Ali").sendKeys(Keys.TAB).sendKeys("Basir").sendKeys(Keys.TAB).sendKeys("2365918255").perform();
        act.click(nameInput).keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT).sendKeys("li"). // Ali
                keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).    // Ctrl+A
                keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).    // Ctrl+C
                sendKeys(Keys.TAB). // press TAB
                keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).    // Ctrl+V
                sendKeys(Keys.TAB). // press TAB
                keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).
                sendKeys(Keys.TAB). // press TAB
                keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).
                perform();

        WebElement link=driver.findElement(By.xpath("//a[normalize-space()='Udemy Courses']"));
        act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();

        List<String> windowIDs= new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(windowIDs.get(1));
        driver.findElement(By.xpath("//a[@href='index.html']")).click();

        driver.switchTo().window(windowIDs.getFirst());
        act.scrollByAmount(0,2000).perform();
        act.sendKeys(Keys.PAGE_DOWN).sendKeys(Keys.PAGE_DOWN).perform();

        driver.findElement(By.xpath("//input[@id='comboBox']")).click();
        act.moveToElement(driver.findElement(By.xpath("//div[@id='dropdown']"))).scrollByAmount(0,100).perform();



    }
}
