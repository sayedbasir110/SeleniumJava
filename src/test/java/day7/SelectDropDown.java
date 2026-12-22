package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SelectDropDown {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement countryDropDown= driver.findElement(By.xpath("//select[@id='country']"));
        Select countrySelect=new Select(countryDropDown);
        // selecting one option from dropdown
        countrySelect.selectByVisibleText("Canada");
        countrySelect.selectByValue("usa");
        countrySelect.selectByIndex(2);

        //capturing all options in dropdown and getting the size
        List<WebElement> options= countrySelect.getOptions(); // webElement
        System.out.println("Number of options: "+options.size());

        for (WebElement option:options){
            System.out.println(option.getText());
        }


        driver.quit();
    }
}
