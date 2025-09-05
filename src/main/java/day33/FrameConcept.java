package day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameConcept {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://netbanking.hdfcbank.com/netbanking/");
        driver.switchTo().frame("login_page");

        WebElement userIdTextBox = driver.findElement(By.xpath("//input[@name='fldLoginUserId']"));
        userIdTextBox.sendKeys("123456789");

        driver.switchTo().defaultContent();
        userIdTextBox.clear();

        userIdTextBox.sendKeys("987654321");

    }
}
