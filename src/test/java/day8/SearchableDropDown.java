package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.List;
import java.util.Locale;

public class SearchableDropDown {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.playwrightautomation.com/practice.html?utm_source=chatgpt.com#section-dropdowns");
        WebElement input= driver.findElement(By.xpath("//input[@id='sd-input']"));
        List<String> searchTexts=List.of("java","python","selenium");
        Actions action=new Actions(driver);
        for (String text:searchTexts){
            Thread.sleep(1000);
            input.clear();
            input.sendKeys(text);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@id='sd-menu']//li")));
            List<WebElement> options= driver.findElements(By.xpath("//ul[@id='sd-menu']//li"));
            for (WebElement option:options){
                if (option.getText().equalsIgnoreCase(text)) action.moveToElement(option).click().perform();
            }
            driver.quit();
        }




    }
}
