package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

public class Locators {
    static void main() throws InterruptedException {
    WebDriver driver= new ChromeDriver();
    driver.get("https://practicesoftwaretesting.com/");
    driver.manage().window().maximize();
    Thread.sleep(1000);
    //List<WebElement> links =driver.findElements(By.tagName("a"));
    //System.out.println("Total number of links: "+links.size());
    //List<WebElement> images= driver.findElements(By.tagName("img"));
      //  System.out.println("total number of images: "+images.size())
        // driver.close();


    }
}
