package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By homePageLogo = By.xpath("//img[@alt='Website for automation practice']");
    By productsButton = By.xpath("//a[contains(text(),'Products')]");
    By cartButton = By.xpath("//a[contains(text(),'Cart')]");
    By loginButton = By.xpath("//a[contains(text(),'Signup / Login')]");
    By logoutButton = By.xpath("//a[contains(text(),'Logout')]");

    public boolean isHomePageDisplayed() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(homePageLogo))
                .isDisplayed();
    }

    public void clickProducts() {
        wait.until(
                ExpectedConditions.elementToBeClickable(productsButton)).click();
    }

    public void clickCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    public void clickLogin() {
        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void clickLogout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }
}