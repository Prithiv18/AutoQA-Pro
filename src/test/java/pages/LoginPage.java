package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By emailField = By.id("user-name");

    By passwordField = By.id("password");

    By loginButton = By.id("login-button");

    By successMessage = By.className("inventory_list");

    By errorMessage = By.xpath("//h3[@data-test='error']");




    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    public void enterEmail(String email) {

        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField));

        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {

        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField));

        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isLoginSuccessful() {

        try {

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successMessage)
            ).isDisplayed();

        } catch (Exception e) {

            return false;
        }
    }
    public String getErrorMessage() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(errorMessage))
                .getText();
    }

    }

