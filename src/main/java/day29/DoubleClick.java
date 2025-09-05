package day29;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://janbaskdemo.com/index.php?route=account/register");
        WebElement privacyPolicyCheckbox = driver.findElement(By.name("agree"));
        Actions actions = new Actions(driver);
        Thread.sleep(5000);
        actions.doubleClick(privacyPolicyCheckbox).perform();
    }
}
