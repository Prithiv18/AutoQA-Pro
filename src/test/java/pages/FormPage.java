package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class FormPage {

    WebDriver driver;
    WebDriverWait wait;

    public FormPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By textInput = By.name("my-text");

    By passwordInput = By.name("my-password");

    By textareaInput = By.name("my-textarea");

    By dropdown = By.name("my-select");

    By checkbox = By.id("my-check-1");

    By radioButton = By.id("my-radio-1");



    By submitButton = By.xpath("//button[@type='submit']");
    By confirmationMessage = By.tagName("body");

    public void openFormPage() {

        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }

    public void enterText(String text) {

        wait.until(
                        ExpectedConditions.visibilityOfElementLocated(textInput))
                .sendKeys(text);
    }

    public void enterPassword(String password) {

        wait.until(
                        ExpectedConditions.visibilityOfElementLocated(passwordInput))
                .sendKeys(password);
    }

    public void enterTextArea(String text) {

        wait.until(
                        ExpectedConditions.visibilityOfElementLocated(textareaInput))
                .sendKeys(text);
    }

    public void selectDropdown(String value) {

        WebElement dropdownElement =
                wait.until(ExpectedConditions.visibilityOfElementLocated(dropdown));

        Select select = new Select(dropdownElement);

        select.selectByVisibleText(value);
    }

    public void clickCheckbox() {

        WebElement check =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(checkbox));

        if (!check.isSelected()) {

            check.click();
        }
    }

    public void clickRadioButton() {

        wait.until(
                        ExpectedConditions.elementToBeClickable(radioButton))
                .click();
    }

    public void clickSubmit() {

        wait.until(
                ExpectedConditions.elementToBeClickable(submitButton)
        ).click();
    }

    public String getConfirmationMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        confirmationMessage
                )
        ).getText();
    }


    public boolean isCheckboxSelected() {

        return driver.findElement(checkbox).isSelected();
    }

    public boolean isRadioButtonSelected() {

        return driver.findElement(radioButton).isSelected();


    }


}