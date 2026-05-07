package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.ProductPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckout() {

        ProductPage productPage = new ProductPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        productPage.openProductsPage();
        productPage.addFirstProductToCart();
        productPage.openCartPage();

        checkoutPage.clickProceedToCheckout();
    }
}