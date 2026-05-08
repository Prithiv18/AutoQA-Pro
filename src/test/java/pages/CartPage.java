package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By cartItem = By.xpath("//tr[contains(@id,'product')]");
    By removeButton = By.xpath("//a[@class='cart_quantity_delete']");
    By emptyCartMessage = By.xpath("//b[contains(text(),'Cart is empty')]");

    public boolean isProductDisplayedInCart() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartItem)
        ).isDisplayed();
    }

    public void removeProduct() {
        wait.until(
                ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    public String getEmptyCartMessage() {
        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(emptyCartMessage))
                .getText();
    }
}
