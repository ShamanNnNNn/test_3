package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchResults = By.cssSelector(".product-layout");
    private final By noResultsMessage = By.cssSelector("#content p:contains('Нет товаров')");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#content")));
    }

    public boolean hasResults() {
        return driver.findElements(searchResults).size() > 0;
    }

    public int getResultsCount() {
        return driver.findElements(searchResults).size();
    }
}