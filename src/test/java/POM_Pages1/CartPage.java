package POM_Pages1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    By checkoutBtn = By.xpath("/html/body/app-root/app-profile/div/div[3]/ul/li[3]/button");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() throws InterruptedException {
    	
    	 
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(checkoutBtn));
        Thread.sleep(2000);

        driver.findElement(checkoutBtn).click();
        Thread.sleep(2000);
    }
}