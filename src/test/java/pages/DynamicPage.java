package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicPage {

    WebDriver driver;
    WebDriverWait wait;

    public DynamicPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // LOCATORS
    By enableButton = By.id("enableAfter");

    By visibleButton = By.id("visibleAfter");

    By colorChangeButton = By.id("colorChange");

    // OPEN PAGE
    public void openDynamicPage() {

        driver.get("https://demoqa.com/dynamic-properties");
    }

    // VERIFY ENABLE BUTTON
    public boolean isEnableButtonEnabled() {

        return wait.until(
                ExpectedConditions.elementToBeClickable(enableButton)
        ).isEnabled();
    }

    // VERIFY VISIBLE BUTTON
    public boolean isVisibleButtonDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(visibleButton)
        ).isDisplayed();
    }

    // CLICK COLOR CHANGE BUTTON
    public void clickColorChangeButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(colorChangeButton)
        ).click();
    }

    // GET CURRENT URL
    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }
}