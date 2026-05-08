package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertPage {

    WebDriver driver;
    WebDriverWait wait;

    public AlertPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // LOCATORS
    By alertButton = By.id("alertButton");

    By confirmButton = By.id("confirmButton");

    By promptButton = By.id("promtButton");

    By confirmResult = By.id("confirmResult");

    By promptResult = By.id("promptResult");

    // OPEN PAGE
    public void openAlertPage() {
        driver.get("https://demoqa.com/alerts");
    }

    // SIMPLE ALERT
    public void clickAlertButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(alertButton)
        ).click();
    }

    public void acceptAlert() {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        alert.accept();
    }

    // CONFIRM ALERT
    public void clickConfirmButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(confirmButton)
        ).click();
    }

    public void dismissAlert() {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        alert.dismiss();
    }

    public String getConfirmResult() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(confirmResult)
        ).getText();
    }

    // PROMPT ALERT
    public void clickPromptButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(promptButton)
        ).click();
    }

    public void enterPromptText(String text) {

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent()
        );

        alert.sendKeys(text);

        alert.accept();
    }

    public String getResultText() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(promptResult)
        ).getText();
    }
}