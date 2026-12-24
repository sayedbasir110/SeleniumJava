package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BootstrapDropDown {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com");
        Thread.sleep(3000);
        WebElement dropDown=driver.findElement(By.xpath("//span[contains(text(),'Select') and @class='bd-select-text text-slate-400']"));
        Actions action = new Actions(driver);
        action.moveToElement(dropDown).click().perform();
        //WebElement SEOption=driver.findElement(By.xpath("//li[text()='Software Engineer']"));
        //action.moveToElement(SEOption).click().perform();
        List<WebElement> options=driver.findElements(By.xpath("//li[@class='bd-select-option']"));
        // getting number of all options in dropdown
        System.out.println(options.size());
        // getting all options text
        for (WebElement option:options){
            System.out.println(option.getText());
        }


    }
}
