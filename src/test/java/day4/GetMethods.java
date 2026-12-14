package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class GetMethods {
    static void main() {
        WebDriver driver = new ChromeDriver();
        // .get(url) - open url in browser
        driver.get("https://practicesoftwaretesting.com/");
        // .getTitle() - returns title of the webpage
        String title=driver.getTitle();
        System.out.println(title);
        // .getCurrentUrl() - returns url of the webpage
        System.out.println(driver.getCurrentUrl());
        // .getPageSource() - returns source code of webpage
        System.out.println(driver.getPageSource());
        // .getWindowHandle() - return window ID of webpage
        System.out.println("current window ID: "+driver.getWindowHandle());
        // getWindowHandles() - return all window IDs of webpage
        driver.findElement(By.linkText("Documentation")).click();
        Set<String> windowIDs= driver.getWindowHandles();
        System.out.println(windowIDs);


    }
}
