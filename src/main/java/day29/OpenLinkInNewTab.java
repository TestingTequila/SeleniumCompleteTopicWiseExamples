package day29;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTab
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://janbaskdemo.com/index.php?route=account/login");
        WebElement forgottenPasswordLink = driver.findElement(By.xpath("//a[text()='Forgotten Password']"));
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).click(forgottenPasswordLink).keyUp(Keys.CONTROL).perform();
    }
}
