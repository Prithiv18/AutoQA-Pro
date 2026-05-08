package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPage;

public class DynamicTest extends BaseTest {

    @Test
    public void testDynamicElements() {

        DynamicPage dynamicPage = new DynamicPage(driver);

        // Open Page
        dynamicPage.openDynamicPage();

        // Verify Enable Button
        Assert.assertTrue(
                dynamicPage.isEnableButtonEnabled()
        );

        // Verify Visible Button
        Assert.assertTrue(
                dynamicPage.isVisibleButtonDisplayed()
        );

        // Click Dynamic Button
        dynamicPage.clickColorChangeButton();

        // Verify URL
        Assert.assertEquals(
                dynamicPage.getCurrentUrl(),
                "https://demoqa.com/dynamic-properties"
        );
    }
}