package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        String email = "basir.sayedali@gmail.com";
        driver.findElement(By.id("_R_c9l6neappb6amH1_")).sendKeys(email);
        driver.findElement(By.name("pass")).sendKeys("gashfkjahhdak");

    }
}
