package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By signupLoginButton = By.xpath("//a[contains(text(),'Signup / Login')]");
    By emailField = By.xpath("//input[@data-qa='login-email']");
    By passwordField = By.xpath("//input[@data-qa='login-password']");
    By loginButton = By.xpath("//button[@data-qa='login-button']");
    By errorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    public void openLoginPage() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginButton)).click();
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

    public void login(String email, String password) {
        openLoginPage();
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(errorMessage))
                .getText();
    }
}
