package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productName = By.cssSelector("h1");
    private final By productPrice = By.cssSelector(".price");
    private final By addToCartButton = By.cssSelector("#button-cart");
    private final By successAlert = By.cssSelector(".alert-success");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(productName));
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }

    public ProductPage addToCart() {
        WebElement cartButton = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        cartButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert));
        return this;
    }
}