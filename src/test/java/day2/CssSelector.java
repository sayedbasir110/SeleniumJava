package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        // tag id - tagName#id
        //driver.findElement(By.cssSelector("input#search-query")).sendKeys("plier");

        //tag class - tagName.className
        //driver.findElement(By.cssSelector("a.nav-link[data-test='nav-contact']")).click();

        // tag attribute - tagName[attribute='value']
        //driver.findElement(By.cssSelector("img[alt='Pliers']")).click();

        driver.findElements(By.cssSelector("#search-query, #hdjash, #asdhsa"));


    }
}
