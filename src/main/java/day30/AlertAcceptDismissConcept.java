package day30;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertAcceptDismissConcept {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        WebElement alertWithOkAndCancelButton=driver.findElement(By.xpath("//a[contains(text(),'OK & Cancel')]"));
        alertWithOkAndCancelButton.click();
        WebElement alertDisplayButton = driver.findElement(By.xpath("//button[@onclick='confirmbox()']"));
        alertDisplayButton.click();
        Alert alert = driver.switchTo().alert();
        Thread.sleep(3000);
        //alert.accept();
        alert.dismiss();
        String printText =driver.findElement(By.xpath("//p[@id='demo']")).getText();
        System.out.println("Print Text: " + printText);

    }
}
