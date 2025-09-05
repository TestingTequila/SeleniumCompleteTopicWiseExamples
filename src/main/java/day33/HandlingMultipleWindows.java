package day33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class HandlingMultipleWindows {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://netbanking.hdfcbank.com/netbanking/");
        driver.switchTo().frame("login_page");

        WebElement ccLoginLink = driver.findElement(By.xpath("//a[contains(text(),'Home Loans')]"));
        ccLoginLink.click();

//        WebElement depositsLink = driver.findElement(By.xpath("//a[contains(text(),'Deposits')]"));
//        depositsLink.click();

        String pwId = driver.getWindowHandle();
        Set<String> cwIds = driver.getWindowHandles();

        for (String id : cwIds) {
            if (!(id.equals(pwId))) {
                driver.switchTo().window(id);
                driver.findElement(By.id("user_id")).sendKeys("5555555");
            }
        }


        driver.switchTo().window(pwId);
        System.out.println("Page Title:  " + driver.getTitle());

        driver.switchTo().frame("login_page");
        WebElement userIdTextBox = driver.findElement(By.xpath("//input[@name='fldLoginUserId']"));
        userIdTextBox.sendKeys("123456789");


    }
}
