package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.enterEmail("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isLoginSuccessful()
        );


    }
}

