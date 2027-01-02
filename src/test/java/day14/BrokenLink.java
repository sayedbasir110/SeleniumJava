package day14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLink {
    static void main() throws MalformedURLException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> links= driver.findElements(By.tagName("a"));
        for (WebElement link:links){
            String hrefValue=link.getAttribute("href");
            if (hrefValue==null||hrefValue.isEmpty()) {
                System.out.println("href attribute is null or empty!");
                continue;
            }
            try {
                URL linkUrl = new URL(hrefValue); // converts href value from string to url
                HttpURLConnection connection = (HttpURLConnection) linkUrl.openConnection(); // open connection to the server
                connection.connect(); // connect to server
                if (connection.getResponseCode() >= 400) System.out.println(hrefValue + " =======> is broken link");
                else System.out.println(hrefValue + " =======> is not a broken link");
            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        }
    }
}
