package day6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertExample {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.llq.vn/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[3]")).click();
        driver.findElement(By.cssSelector("li#item-alertsWindows-1")).click();
        //driver.findElement(By.xpath("//button[@id='alertButton']")).click();
        //Alert alert = driver.switchTo().alert();
        //alert.accept();

        //How can we check the delay of displaying this alert? It has defect!!!
        driver.findElement(By.xpath("(//button[@type='button'])[3]")).click();
        Alert alert= wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        //driver.findElement(By.cssSelector("button#confirmButton")).click();
        //System.out.println(alert.getText());
        //alert.dismiss();

        //driver.findElement(By.xpath("//button[@id='promtButton']")).click();



    }
}
