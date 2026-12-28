package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UploadFile {
    static void main() {
        WebDriver driver = new ChromeDriver();
        //ChromeDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

        // uploading single file
        //driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\basir\\Desktop\\6523846.webp");

        // uploading multiple files
        String file1="C:\\Users\\basir\\Desktop\\6523846.webp";
        String file2="C:\\Users\\basir\\Downloads\\idea-2026.3.2.exe";
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);

    }
}
