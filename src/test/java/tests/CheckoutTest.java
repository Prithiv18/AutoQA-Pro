package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckout() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.enterEmail("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        ProductPage productPage = new ProductPage(driver);

        productPage.addProductToCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Prithiv");

        checkoutPage.enterLastName("Raj");

        checkoutPage.enterPostalCode("600001");

        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        Assert.assertTrue(
                checkoutPage.isCheckoutSuccessful()
        );
    }
}