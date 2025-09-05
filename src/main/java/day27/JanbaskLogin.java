package day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JanbaskLogin
{
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://janbaskdemo.com/index.php?route=account/login");
        WebElement emailTextBox= driver.findElement(By.xpath("//input[@id='input-email']"));
        emailTextBox.sendKeys("jason.roger@janbask.com");
        System.out.println("TextBox Value Entered is : "+emailTextBox.getAttribute("value"));
        WebElement loginButton=driver.findElement(By.xpath("//input[@type='submit']"));
        loginButton.click();
        WebElement forgottenPasswordLink= driver.findElement(By.xpath("//a[text()='Forgotten Password']"));
        String forgottenPasswordLinkText = forgottenPasswordLink.getText();
        System.out.println("forgottenPasswordLinkText: " + forgottenPasswordLinkText);
        WebElement passwordTextBox= driver.findElement(By.xpath("//input[@id='input-password']"));
        String classAttributeValue=passwordTextBox.getAttribute("class");
        System.out.println("classAttributeValue: " + classAttributeValue);

    }
}
