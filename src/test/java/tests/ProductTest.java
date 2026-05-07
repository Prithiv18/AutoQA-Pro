package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void testSearchProduct() {

        ProductPage productPage = new ProductPage(driver);

        productPage.openProductsPage();
        productPage.searchProduct("Blue Top");

        Assert.assertTrue(productPage.verifyProductResults());
    }
}
