package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class BrowserMethods {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://practicesoftwaretesting.com/");
        driver.findElement(By.linkText("Documentation")).click();
        String parentWindowID=driver.getWindowHandle();
        System.out.println("Parent window ID: "+ parentWindowID);
        List<String> windowIDs=new ArrayList<>(driver.getWindowHandles());
        System.out.println(windowIDs.get(0));
        System.out.println(windowIDs.get(1));
        String focusedWindowTitle= driver.switchTo().window(windowIDs.get(1)).getTitle();
        System.out.println(focusedWindowTitle);
        System.out.println(driver.switchTo().window(parentWindowID).getTitle());
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com/");
        System.out.println(driver.getTitle());
        //System.out.println(driver.findElement(By.xpath("//title")).getText());

    }
}
