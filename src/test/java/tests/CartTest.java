package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCart() {


        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.enterEmail("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        ProductPage productPage = new ProductPage(driver);

        productPage.addProductToCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        Assert.assertTrue(
                cartPage.isProductDisplayed()
        );
    }
}