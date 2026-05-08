package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

import java.time.Duration;

public class AlertTest extends BaseTest {

    @Test
    public void testAlerts() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        AlertPage alertPage = new AlertPage(driver);

        // Open Alerts Page
        alertPage.openAlertPage();

        // Simple Alert
        alertPage.clickAlertButton();

        wait.until(ExpectedConditions.alertIsPresent());

        alertPage.acceptAlert();

        // Confirm Alert - OK
        alertPage.clickConfirmButton();

        wait.until(ExpectedConditions.alertIsPresent());

        alertPage.acceptAlert();

        Assert.assertTrue(
                alertPage.getConfirmResult().contains("Ok")
        );

        // Confirm Alert - Cancel
        alertPage.clickConfirmButton();

        wait.until(ExpectedConditions.alertIsPresent());

        alertPage.dismissAlert();

        Assert.assertTrue(
                alertPage.getConfirmResult().contains("Cancel")
        );

        // Prompt Alert
        alertPage.clickPromptButton();

        wait.until(ExpectedConditions.alertIsPresent());

        alertPage.enterPromptText("Prithiv");

        Assert.assertTrue(
                alertPage.getResultText().contains("Prithiv")
        );
    }
}