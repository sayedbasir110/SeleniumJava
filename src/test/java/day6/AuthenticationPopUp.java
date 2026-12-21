package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AuthenticationPopUp {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //syntax
        //driver.get("https://username:password@the-internet.herokuapp.com/basic_auth?utm_source=chatgpt.com");
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth?utm_source=chatgpt.com");
        System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());

    }
}
