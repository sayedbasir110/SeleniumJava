package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class NavigationalMethods {
    static void main() throws MalformedURLException, InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        URL myURL=new URL("https://practicesoftwaretesting.com/");
        driver.navigate().to(myURL);
        driver.findElement(By.xpath("//img[@alt='Pliers']")).click();
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        driver.navigate().forward();
        driver.findElement(By.cssSelector("button[id='btn-increase-quantity']")).click();
        driver.findElement(By.cssSelector("button[id='btn-increase-quantity']")).click();
        Thread.sleep(2000);
        driver.navigate().refresh();


    }
}
