package POM_Pages1;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    By addToCart = By.xpath("//*[@id=\"products\"]/div[1]/div[2]/div[3]/div/div/button[2]");
    By cartBtn = By.xpath("//button[@routerlink='/dashboard/cart']");
    By conBtn = By.xpath("/html/body/app-root/app-profile/div/div[1]/button");
    By viewBtn = By.xpath("/html/body/app-root/app-dashboard/section[2]/div[1]/div[2]/div[2]/div/div/button[1]");
    By atcBtn = By.xpath("/html/body/app-root/app-product-details/div/div/div[2]/div/div[1]/button");
    By rcBtn = By.xpath("/html/body/app-root/app-product-details/app-sidebar/nav/ul/li[4]/button/label");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addProductToCart() throws InterruptedException {

        driver.findElement(addToCart).click();
        Thread.sleep(2000);

        driver.findElement(cartBtn).click();
        Thread.sleep(2000);
        
        driver.findElement(conBtn).click();
        Thread.sleep(2000);
        
        driver.findElement(viewBtn).click();
        Thread.sleep(2000);
        
        driver.findElement(atcBtn).click();
        Thread.sleep(2000);
        
        driver.findElement(rcBtn).click();
        Thread.sleep(2000);
        
        
     }
 }

