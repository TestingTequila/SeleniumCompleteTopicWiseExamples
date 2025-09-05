package day28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        WebElement source = driver.findElement(By.xpath("//a[@class='button button-orange' and text()=' BANK ']"));
        WebElement destination = driver.findElement(By.xpath("//ol[@id='bank']/li"));

        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, destination).perform();
    }
}
