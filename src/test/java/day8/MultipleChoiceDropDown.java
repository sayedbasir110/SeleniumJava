package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MultipleChoiceDropDown {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement colorsDropDown=driver.findElement(By.xpath("//select[@id='colors']"));
        Select selectColor=new Select(colorsDropDown);
        selectColor.selectByVisibleText("Red");
        selectColor.selectByVisibleText("Blue");
        selectColor.deselectAll();
    }
}
