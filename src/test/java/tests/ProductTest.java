package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void testSearchProduct() {


        ProductPage productPage = new ProductPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.enterEmail("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();
    }
}