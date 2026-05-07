package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;


import java.time.Duration;
import java.util.List;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By productsButton = By.xpath("//a[contains(text(),'Products')]");
    By searchBox = By.id("search_product");
    By searchButton = By.id("submit_search");
    By productResults = By.xpath("//div[@class='productinfo text-center']");
    By addToCartButton = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");
    By cartButton = By.xpath("//a[contains(text(),'Cart')]");

    public void openProductsPage() {
        wait.until(ExpectedConditions.elementToBeClickable(productsButton)).click();
    }

    public void searchProduct(String productName) {

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        searchInput.clear();
        searchInput.sendKeys(productName);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public boolean verifyProductResults() {

        List<WebElement> results = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productResults));

        return results.size() > 0;
    }

    public void addFirstProductToCart() {

        WebElement addCart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(addToCartButton));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", addCart);

        wait.until(ExpectedConditions.elementToBeClickable(addCart));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", addCart);

        wait.until(
                        ExpectedConditions.elementToBeClickable(continueShoppingButton))
                .click();
    }

    public void openCartPage() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartButton)).click();
    }

}
