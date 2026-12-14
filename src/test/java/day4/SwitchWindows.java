package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SwitchWindows {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        String parentWindowId= driver.getWindowHandle();
        driver.findElement(By.linkText("Documentation")).click();
        Set<String> windowIDs= driver.getWindowHandles();
        for (String window:windowIDs){
            if (!window.equals(parentWindowId)) driver.switchTo().window(window);
        }

        Thread.sleep(3000);
        boolean isTitleDisplayed= driver.findElement(By.xpath("//a/span[text()='Practice Software Testing']")).isDisplayed();
        if (isTitleDisplayed) System.out.println("Test passed!");
        else System.out.println("Test failed");
    }
}
