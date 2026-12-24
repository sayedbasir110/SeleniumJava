package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AutoSuggestDropDown {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        driver.findElement(By.xpath("//textarea[@aria-label='Search']")).sendKeys("canada");
        List<WebElement> suggestions= driver.findElements(By.xpath("//ul[@role='listbox']//li"));
        for (WebElement suggestion:suggestions){
            if (suggestion.getText().contains("canada news")){
                suggestion.click();
                break;
            }
        }
        //driver.quit();
    }
}
