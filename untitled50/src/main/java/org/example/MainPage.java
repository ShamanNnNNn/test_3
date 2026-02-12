package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.example.Product;

import java.time.Duration;
import java.util.List;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.cssSelector("input[name='search']");
    private final By searchButton = By.cssSelector("#search button");

    private final By productContainers = By.cssSelector(".product-layout .product-thumb");

    private final By iphoneLink = By.cssSelector("a[href*='product_id=40'], a[href*='iphone']");
    private final By macbookLink = By.cssSelector("a[href*='product_id=43'], a[href*='macbook']");
    private final By appleCinemaLink = By.cssSelector("a[href*='product_id=42'], a[href*='cinema']");
    private final By canonLink = By.cssSelector("a[href*='product_id=30'], a[href*='canon']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public MainPage open() {
        driver.get("https://demo-opencart.ru");
        wait.until(ExpectedConditions.presenceOfElementLocated(productContainers));
        return this;
    }

    public ProductItem getIphone() {
        WebElement productElement = findProductByLink(iphoneLink);
        return new ProductItem(driver, productElement, "iPhone", "40");
    }

    public ProductItem getMacbook() {
        WebElement productElement = findProductByLink(macbookLink);
        return new ProductItem(driver, productElement, "MacBook", "43");
    }

    public ProductItem getAppleCinema() {
        WebElement productElement = findProductByLink(appleCinemaLink);
        return new ProductItem(driver, productElement, "Apple Cinema", "42");
    }

    public ProductItem getCanon() {
        WebElement productElement = findProductByLink(canonLink);
        return new ProductItem(driver, productElement, "Canon", "30");
    }

    private WebElement findProductByLink(By linkLocator) {
        try {
            WebElement link = driver.findElement(linkLocator);
            return link.findElement(By.xpath("./ancestor::div[contains(@class, 'product-thumb')]"));
        } catch (Exception e) {
            throw new RuntimeException("Товар не найден на главной странице", e);
        }
    }

    public List<WebElement> getAllProducts() {
        return driver.findElements(productContainers);
    }

    public SearchResultsPage search(String query) {
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        searchField.clear();
        searchField.sendKeys(query);

        WebElement searchBtn = driver.findElement(searchButton);
        searchBtn.click();

        return new SearchResultsPage(driver);
    }

    public static class ProductItem {
        private final WebDriver driver;
        private final WebElement rootElement;
        private final String productName;
        private final String productId;

        private final By nameLocator = By.cssSelector(".caption h4 a");
        private final By priceLocator = By.cssSelector(".caption .price");
        private final By addToCartBtnLocator = By.cssSelector(".button-group button[onclick*='cart.add']");
        private final By addToWishlistBtnLocator = By.cssSelector(".button-group button[onclick*='wishlist.add']");
        private final By addToCompareBtnLocator = By.cssSelector(".button-group button[onclick*='compare.add']");

        public ProductItem(WebDriver driver, WebElement rootElement, String productName, String productId) {
            this.driver = driver;
            this.rootElement = rootElement;
            this.productName = productName;
            this.productId = productId;
        }

        public String getName() {
            try {
                return rootElement.findElement(nameLocator).getText().trim();
            } catch (Exception e) {
                return productName;
            }
        }

        public String getPrice() {
            try {
                return rootElement.findElement(priceLocator).getText().trim();
            } catch (Exception e) {
                return "Цены нет";
            }
        }

        public String getId() {
            return productId;
        }

        public ProductItem addToCart() {
            try {
                WebElement cartButton = rootElement.findElement(addToCartBtnLocator);
                System.out.println("В корзину: " + getName());
                cartButton.click();
                System.out.println("Товар добавлен в корзину");

                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
                } catch (Exception e) {
                }

            } catch (Exception e) {
                System.out.println("Не добавлен в корзину: " + e.getMessage());
            }
            return this;
        }


        public ProductItem addToWishlist() {
            try {
                WebElement wishlistButton = rootElement.findElement(addToWishlistBtnLocator);
                System.out.println("В закладки: " + getName());
                wishlistButton.click();
                System.out.println("Товар добавлен в закладки");
            } catch (Exception e) {
                System.out.println("Ошибка добавления в закладки: " + e.getMessage());
            }
            return this;
        }

        public ProductItem addToCompare() {
            try {
                WebElement compareButton = rootElement.findElement(addToCompareBtnLocator);
                System.out.println("В сравнение: " + getName());
                compareButton.click();
                System.out.println("Товар добавлен в сравнение");
            } catch (Exception e) {
                System.out.println("Ошибка добавления в сравнение: " + e.getMessage());
            }
            return this;
        }


        public ProductPage clickOnName() {
            try {
                WebElement nameLink = rootElement.findElement(nameLocator);
                System.out.println("Открытие товара: " + getName());
                nameLink.click();
                System.out.println("Переход выполнен");
                return new ProductPage(driver);
            } catch (Exception e) {
                System.out.println("Ошибка открытия страницы: " + e.getMessage());
                return null;
            }
        }

        public boolean isDisplayed() {
            try {
                return rootElement.isDisplayed();
            } catch (Exception e) {
                return false;
            }
        }

        @Override
        public String toString() {
            return String.format("ProductItem{name='%s', id='%s', price='%s'}",
                    getName(), getId(), getPrice());
        }
    }
}