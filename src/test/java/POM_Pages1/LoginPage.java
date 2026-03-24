package POM_Pages1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By txt_email = By.id("userEmail");
    By txt_password = By.id("userPassword");
    By btn_login = By.id("login");

    // Actions
    public void enterEmail() throws InterruptedException {
        driver.findElement(txt_email).sendKeys("abcduser@gmail.com");
        Thread.sleep(2000);
    }

    public void enterPassword() throws InterruptedException {
        driver.findElement(txt_password).sendKeys("Abcd#4567");
        Thread.sleep(2000);
    }

    public void clickLogin() throws InterruptedException {
        driver.findElement(btn_login).click();
        Thread.sleep(2000);
    }

    // Complete login method
    public void login() throws InterruptedException {

        enterEmail();
        enterPassword();
        clickLogin();
    }
}