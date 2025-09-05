package day31;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JsScrollUpAndDown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.toolsqa.com/");
        WebElement moveNext = driver.findElement(By.xpath("//button[@class='btn btn-circle next']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", moveNext);//scroll Down

        Thread.sleep(3000);
        WebElement enrollButton= driver.findElement(By.xpath("//a[contains(text(),'Enroll')]"));
        js.executeScript("arguments[0].scrollIntoView(true)", enrollButton);//scroll Up

    }
}
