package day28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {
    public static void main(String[] args) {

        //1- Open the browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //2- Enter the url
        driver.get("https://janbaskdemo.com/");

        WebElement cookwareMenuItem = driver.findElement(By.xpath("//ul[@id='nav-one']//a[text()='cookware']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(cookwareMenuItem).perform();

        WebElement kitchenToolsLink= driver.findElement(By.xpath("(//a[text()='kitchen tools'])[2]"));
        kitchenToolsLink.click();

        if(driver.getTitle().equals("kitchen tools"))
        {
            System.out.println("We are Kitchen Tools Page..");
        }

    }
}
