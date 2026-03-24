package testcases1;

import org.testng.annotations.Test;

import helper1.BaseTest;
import POM_Pages1.LoginPage;
import POM_Pages1.ProductPage;
import POM_Pages1.CartPage;
import POM_Pages1.CheckoutPage;
import POM_Pages1.LogoutPage;


public class EcommerceTest extends BaseTest {

    @Test
    public void completeEcommerceFlow() throws InterruptedException {
    	

        LoginPage login = new LoginPage(driver);
        login.login();

        ProductPage product = new ProductPage(driver);
        product.addProductToCart();

        CartPage cart = new CartPage(driver);
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.checkoutProduct();

        LogoutPage logout = new LogoutPage(driver);
        logout.clickSignOut();
    }
}