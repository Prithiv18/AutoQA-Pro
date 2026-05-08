package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By firstNameField = By.id("first-name");

    By lastNameField = By.id("last-name");

    By postalCodeField = By.id("postal-code");

    By continueButton = By.id("continue");

    By placeOrderButton = By.id("finish");

    By successMessage = By.className("complete-header");

    By proceedToCheckout = By.id("checkout");


    By finishButton = By.id("finish");







    public void proceedToCheckout() {

        WebElement checkout = wait.until(
                ExpectedConditions.presenceOfElementLocated(proceedToCheckout));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        checkout);

        wait.until(
                ExpectedConditions.elementToBeClickable(checkout));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", checkout);
    }

    public void placeOrder() {

        wait.until(
                        ExpectedConditions.elementToBeClickable(placeOrderButton))
                .click();



    }
    public void enterLastName(String lastName) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastNameField)
        ).sendKeys(lastName);
    }
    public void enterPostalCode(String postalCode) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(postalCodeField)
        ).sendKeys(postalCode);
    }
    public void clickContinue() {

        wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        ).click();
    }
    public void clickFinish() {

        wait.until(
                ExpectedConditions.elementToBeClickable(finishButton)
        ).click();
    }

    public boolean isCheckoutSuccessful() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("complete-header")
                )
        ).getText().contains("Thank you");
    }


    public void enterFirstName(String firstName) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstNameField)
        ).sendKeys(firstName);
    }
}
