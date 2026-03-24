package POM_Pages1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

public class CheckoutPage {

    WebDriver driver;
    JavascriptExecutor js;

    By country = By.xpath("/html/body/app-root/app-order/section/div/div/div[2]/div/div/div[3]/div[2]/div[2]/div/div[1]/div/input");
    By india = By.xpath("/html/body/app-root/app-order/section/div/div/div[2]/div/div/div[3]/div[2]/div[2]/div/div[1]/div/section/button[2]");
    By placeOrder = By.xpath("/html/body/app-root/app-order/section/div/div/div[2]/div/div/div[3]/div[2]/div[2]/div/div[2]/a");
    By orderDetails = By.xpath("/html/body/app-root/app-thanksorder/body/table/tbody/tr/td/table/tbody/tr[6]/td/table/tbody/tr[3]/button");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
    }

    public void checkoutProduct() throws InterruptedException {

        // Scroll to country field
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(country));
        driver.findElement(country).sendKeys("India");
        Thread.sleep(2000);

        driver.findElement(india).click();
        Thread.sleep(2000);

        // Scroll to Place Order button
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(placeOrder));
        driver.findElement(placeOrder).click();
        Thread.sleep(2000);

        // Scroll to Order Details button
        js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(orderDetails));
        driver.findElement(orderDetails).click();
        Thread.sleep(2000);

        // ✅ Scroll back to TOP of the page
        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(2000);
    }
}