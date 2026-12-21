package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import day4.RandomEmailGenerator;

import java.time.Duration;

public class ToolBoxRegistration {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        //Test steps
        driver.navigate().to("https://practicesoftwaretesting.com/");
        driver.findElement(By.linkText("Sign in")).click();
        driver.findElement(By.linkText("Register your account")).click();
        String firstName="John";
        String lastName="Deo";
        driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys(firstName);
        driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys(lastName);
        driver.findElement(By.xpath("//input[@id='dob']")).sendKeys("2000-01-01");
        WebElement countryDropDown= driver.findElement(By.xpath("//select[@id='country']"));
        Select select = new Select(countryDropDown);
        select.selectByVisibleText("Canada");
        driver.findElement(By.xpath("//input[@id='postal_code']")).sendKeys("V5A 3Z2");
        driver.findElement(By.xpath("//input[@id='house_number']")).sendKeys("4352");
        driver.findElement(By.xpath("//input[@id='street']")).clear();
        driver.findElement(By.xpath("//input[@id='street']")).sendKeys("Halifax St");
        driver.findElement(By.xpath("//input[@id='city']")).clear();
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Burnaby");
        driver.findElement(By.xpath("//input[@id='state']")).clear();
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("BC");
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("2365918000");
        String email= RandomEmailGenerator.randomEmailGenerator(firstName,lastName);
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys(email);
        String password="110@$John";
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//button[contains(text(),'Register')]")).click();
        driver.findElement(By.xpath("//input[@placeholder='Your email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
        driver.findElement(By.xpath("//input[@aria-label='Login']")).click();
        boolean myActElement = driver.findElement(By.xpath("//h1[text()='My account']")).isDisplayed();
        if (myActElement) System.out.println("Test Passed");
        else System.out.println("Test failed");
        driver.quit();










    }
}
