package day36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class CloseFunctionExample {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://netbanking.hdfcbank.com/netbanking/");
        driver.switchTo().frame("login_page");

        WebElement ccLoginLink = driver.findElement(By.xpath("//a[contains(text(),'Home Loans')]"));
        ccLoginLink.click();

        WebElement depositLink = driver.findElement(By.xpath("//a[contains(text(),'Deposits')]"));
        depositLink.click();

        Set<String> allWindowId = driver.getWindowHandles();
        System.out.println(allWindowId);

        String parentWindowId = driver.getWindowHandle();
        String expectedPageTitle = "HDFC Online Deposit Login";
        for (String windowId : allWindowId) {
            if (!(windowId.equals(parentWindowId))) {
                driver.switchTo().window(windowId);
                driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
                String actualTitle = driver.getTitle();
                if (actualTitle.equals(expectedPageTitle)) {
                    System.out.println("actualTitle: " + actualTitle);
                    WebElement panTextBox = driver.findElement(By.id("txtPANEmail"));
                    panTextBox.sendKeys("ASDER4567YU");

                }
            }
        }
        Thread.sleep(5000);
        driver.close();
    }
}
