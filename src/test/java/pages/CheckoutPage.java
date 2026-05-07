package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By proceedToCheckout = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");

    public void clickProceedToCheckout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(proceedToCheckout)).click();
    }

    public void clickPlaceOrder() {
        wait.until(
                ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }
}
