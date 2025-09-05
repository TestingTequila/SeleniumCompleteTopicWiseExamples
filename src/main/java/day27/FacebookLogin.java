package day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin
{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        String pageTitle= driver.getTitle();
        if(pageTitle.contains("Facebook"))
        {
            System.out.println("pageTitle: "+ pageTitle);
        }
        else
        {
            System.out.println("Not a FB Page");
        }

        WebElement forgottenPasswordLink= driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
        forgottenPasswordLink.click();
        String pageUrl=driver.getCurrentUrl();
        System.out.println("pageUrl: " + pageUrl);

        driver.manage().window().maximize();
        driver.close();
    }
}
