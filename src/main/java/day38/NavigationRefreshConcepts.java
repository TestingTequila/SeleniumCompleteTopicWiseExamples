package day38;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationRefreshConcepts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
        driver.navigate().to("https://x.com/");
        driver.navigate().back();

        WebElement emailTextBox = driver.findElement(By.id("email"));
        emailTextBox.sendKeys("Test@1234");
        Thread.sleep(3000);
        driver.navigate().refresh();
    }
}
