package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.TablePage;



public class TableTest extends BaseTest {

    @Test

    public void testTableOperations() {

        TablePage tablePage = new TablePage(driver);

        tablePage.openTablePage();

        Assert.assertTrue(
                tablePage.isTableDisplayed()
        );

        String beforeSort = tablePage.getFirstRowData();

        tablePage.clickColumnHeader();

        String afterSort = tablePage.getFirstRowData();

        Assert.assertNotEquals(
                beforeSort,
                afterSort
        );
    }
}