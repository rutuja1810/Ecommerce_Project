package POM_Pages1;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {

    WebDriver driver;

    // Locator
    By signoutBtn = By.xpath("/html/body/app-root/app-thanksorder/app-sidebar/nav/ul/li[5]/button");

    // Constructor
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Sign Out
    public void clickSignOut() throws InterruptedException {

        driver.findElement(signoutBtn).click();
        Thread.sleep(2000);
    }
}