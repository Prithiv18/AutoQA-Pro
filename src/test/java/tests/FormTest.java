package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @Test

    public void testValidFormSubmission() {

        FormPage formPage = new FormPage(driver);

        formPage.openFormPage();

        formPage.enterText("Prithiv");
        formPage.enterPassword("test123");
        formPage.enterTextArea("Automation Testing");

        formPage.selectDropdown("Two");

        formPage.clickCheckbox();
        formPage.clickRadioButton();

        formPage.clickSubmit();

        Assert.assertTrue(
                formPage.getConfirmationMessage()
                        .toLowerCase()
                        .contains("success")
        );
        Assert.assertFalse(
                formPage.getConfirmationMessage().isEmpty()
        );
    }

    @Test

    public void testCheckboxSelection() {

        FormPage formPage = new FormPage(driver);

        formPage.openFormPage();

        formPage.clickCheckbox();

        Assert.assertTrue(formPage.isCheckboxSelected());
    }

    @Test

    public void testRadioButtonSelection() {

        FormPage formPage = new FormPage(driver);

        formPage.openFormPage();

        formPage.clickRadioButton();

        Assert.assertTrue(formPage.isRadioButtonSelected());
    }

    @Test

    public void testEmptyFormSubmission() {

        FormPage formPage = new FormPage(driver);

        formPage.openFormPage();

        formPage.clickSubmit();

        Assert.assertTrue(
                formPage.getConfirmationMessage()
                        .contains("Form submitted"));
    }
}