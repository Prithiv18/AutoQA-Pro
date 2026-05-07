package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][]{
                {"valid@gmail.com", "validpassword"},
                {"invalid@gmail.com", "wrongpassword"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String email, String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(email, password);
    }
}
