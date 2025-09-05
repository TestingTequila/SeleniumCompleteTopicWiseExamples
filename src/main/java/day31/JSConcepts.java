package day31;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSConcepts {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        WebElement emailTextBox = driver.findElement(By.xpath("//input[@id='email']"));
        WebElement passwordTextBox = driver.findElement(By.xpath("//input[@id='pass']"));
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('value', 'azarara321@gmail.com')", emailTextBox);
        js.executeScript("arguments[0].setAttribute('value', '12345')", passwordTextBox);

        //fetching the value of email/password textBox

        Object object= js.executeScript("return arguments[0].getAttribute('value')", emailTextBox);
        String emailText = (String)object;
        System.out.println("Email Text box Value entered is : " + emailText);

        Object obj= js.executeScript("return arguments[0].getAttribute('value')", passwordTextBox);
        String passText= (String)obj;
        System.out.println("Password Text box Value entered is : " + passText);


        js.executeScript("arguments[0].click()", loginButton);

        driver.close();

    }
}
