package day32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementIsSelected {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://janbaskdemo.com/index.php?route=account/register");

        WebElement continueButton = driver.findElement(By.id("submitbtn"));
        System.out.println("Continue Button is Enabled: " + continueButton.isEnabled());//false

        WebElement checkbox = driver.findElement(By.name("agree"));
        //checkbox.click();
        System.out.println("Checkbox is Selected: " + checkbox.isSelected()); //true

        driver.close();
    }
}
