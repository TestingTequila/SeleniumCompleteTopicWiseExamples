package day30;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertGetText {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        WebElement alertDisplayButton = driver.findElement(By.xpath("//button[@onclick='alertbox()']"));
        alertDisplayButton.click();
        Alert alert = driver.switchTo().alert();
        Thread.sleep(3000);
        String alertTextBoxText=alert.getText();
        System.out.println("Alert Text Box Text: " + alertTextBoxText);
        alert.accept();
        driver.close();
    }
}
