package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TablePage {

    WebDriver driver;
    WebDriverWait wait;

    public TablePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By sortableTable = By.id("table1");

    By firstHeader = By.xpath("(//th)[1]");

    By firstRow = By.xpath("(//table/tbody/tr)[1]");

    By nextPageButton = By.xpath("//a[text()='Next']");

    public void openTablePage() {

        driver.get("https://the-internet.herokuapp.com/tables");
    }

    public boolean isTableDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sortableTable)
        ).isDisplayed();
    }

    public String getFirstRowData() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstRow)
        ).getText();
    }

    public void clickColumnHeader() {

        WebElement header = wait.until(
                ExpectedConditions.elementToBeClickable(firstHeader)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", header);
    }

    public void clickNextPage() {

        wait.until(
                ExpectedConditions.elementToBeClickable(nextPageButton)
        ).click();
    }
}