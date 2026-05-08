package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    By productItem = By.className("inventory_item");
    By productsButton = By.xpath("//a[contains(text(),'Products')]");
    By searchBox = By.id("search_product");
    By searchButton = By.id("submit_search");
    By productResults = By.xpath("//div[@class='productinfo text-center']");
    

    By continueShoppingButton =
            By.xpath("//button[contains(text(),'Continue Shopping')]");
    By cartButton = By.xpath("//a[contains(text(),'Cart')]");
    By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");



    public void openProductsPage() {
        driver.get("https://www.saucedemo.com/inventory.html");
    }

    public void searchProduct(String productName) {

        wait.until(
                        ExpectedConditions.visibilityOfElementLocated(searchBox))
                .sendKeys(productName);

        wait.until(
                        ExpectedConditions.elementToBeClickable(searchButton))
                .click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(productResults));
    }

    public boolean verifyProductResults() {

        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productResults));

        return results.size() > 0;
    }

    public void addFirstProductToCart() {

        WebElement addCart = wait.until(
                ExpectedConditions.presenceOfElementLocated(addToCartButton));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        addCart);

        wait.until(
                ExpectedConditions.elementToBeClickable(addCart));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", addCart);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        continueShoppingButton));

        wait.until(
                        ExpectedConditions.elementToBeClickable(
                                continueShoppingButton))
                .click();
    }

    public void openCartPage() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

    By searchedProduct = By.xpath("//div[@class='productinfo text-center']/p");

    public boolean isProductDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productItem)
        ).isDisplayed();
    }
    public void addProductToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();
    }
}
