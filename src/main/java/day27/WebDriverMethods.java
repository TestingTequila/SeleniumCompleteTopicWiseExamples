package day27;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        String pageTitle = driver.getTitle();
        System.out.println("Page Title is: " + pageTitle);
        String url = driver.getCurrentUrl();
        System.out.println("The Url of current Page is: " + url);
        driver.manage().window().maximize();
        driver.close();


    }
}

