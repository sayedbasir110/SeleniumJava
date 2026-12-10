package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Locators {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        List<WebElement> items=driver.findElements(By.className("card-img-top"));
        System.out.println("items: "+items.size());
        items.get(0).click();
    }
}
