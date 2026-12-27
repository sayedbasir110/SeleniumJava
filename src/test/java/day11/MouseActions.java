package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MouseActions {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        // creating Actions class object
        Actions action = new Actions(driver);
        WebElement pointMeBtn=driver.findElement(By.xpath("//button[normalize-space()='Point Me']"));
        // move to an element
        action.moveToElement(pointMeBtn).perform();
        WebElement mobile=driver.findElement(By.xpath("//a[normalize-space()='Mobiles']"));
        // clicking on an element
        action.moveToElement(mobile).click().perform();
        //action.click(mobile).perform();

        // right click- ContextClick
        //action.moveToElement(pointMeBtn).contextClick().perform();
        WebElement textBox= driver.findElement(By.xpath("//input[@id='field1']"));
        textBox.clear();
        textBox.sendKeys("Selenium");
        WebElement btn= driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
        action.doubleClick(btn).perform();

        // drag and drop
        WebElement source= driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement target= driver.findElement(By.xpath("//div[@id='droppable']"));
        /*
        action.dragAndDrop(source,target).perform();
        // drag and drop by offset
        System.out.println(source.getLocation());
        action.dragAndDropBy(source,100,100).perform();

         */
        //System.out.println(target.getLocation());
        // click and hold
        action.clickAndHold(source).moveToElement(target).release().perform();
        action.clickAndHold(source).pause(Duration.ofSeconds(2)).release().perform();// doesn't move the element just wait for 2 sends and release the left click








    }
}
