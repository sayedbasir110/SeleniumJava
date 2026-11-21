package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriverDemo {
    static void main() throws InterruptedException {
        /* Test case:
        1. open google.com
        2. check if the title is Google or not

         */
        WebDriver driver = new EdgeDriver();
        // URL
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        String actualTitle = driver.getTitle();
        String expectedTitle= "Google";
        //if (actualTitle.equals(expectedTitle)) System.out.println("Test passed!");
        //else System.out.println("Test failed!");
        driver.findElement(By.className("gb_A")).click();
        driver.findElement(By.name("identifier")).sendKeys("basir.sayedali@gmail.com");
        driver.close();


    }
}
