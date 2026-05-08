package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCart() {

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.openProductsPage();

        productPage.addFirstProductToCart();

        productPage.openCartPage();

        Assert.assertTrue(
                cartPage.isProductDisplayedInCart()
        );
    }
}