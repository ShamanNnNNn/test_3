package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Product {
    private final WebDriver driver;
    private final WebElement productElement;
    private final int index;

    private static final By PRODUCT_NAME = By.cssSelector(".caption h4 a");
    private static final By PRODUCT_LINK = By.cssSelector(".caption h4 a");
    private static final By PRODUCT_IMAGE = By.cssSelector(".image a");
    private static final By PRODUCT_DESCRIPTION = By.cssSelector(".caption p:first-of-type");
    private static final By PRODUCT_PRICE = By.cssSelector(".caption .price");

    private static final By ADD_TO_CART_BUTTON = By.cssSelector(".button-group button[onclick*='cart.add']");
    private static final By ADD_TO_WISHLIST_BUTTON = By.cssSelector(".button-group button[onclick*='wishlist.add']");
    private static final By ADD_TO_COMPARE_BUTTON = By.cssSelector(".button-group button[onclick*='compare.add']");


    public Product(WebDriver driver, WebElement productElement, int index) {
        this.driver = driver;
        this.productElement = productElement;
        this.index = index;
    }

    public String getId() {
        try {
            WebElement cartButton = productElement.findElement(ADD_TO_CART_BUTTON);
            String onclick = cartButton.getAttribute("onclick");
            if (onclick != null && onclick.contains("cart.add(")) {
                int start = onclick.indexOf("'") + 1;
                int end = onclick.indexOf("'", start);
                if (start > 0 && end > start) {
                    return onclick.substring(start, end);
                }
            }
        } catch (Exception e) {
            try {
                WebElement link = productElement.findElement(PRODUCT_LINK);
                String href = link.getAttribute("href");
                if (href != null && href.contains("product_id=")) {
                    return href.substring(href.indexOf("product_id=") + 11);
                }
            } catch (Exception ex) {
            }
        }
        return "unknown_" + index;
    }

    public String getName() {
        try {
            WebElement nameElement = productElement.findElement(PRODUCT_NAME);
            return nameElement.getText().trim();
        } catch (Exception e) {
            return "Unknown Product " + index;
        }
    }


    public String getUrl() {
        try {
            WebElement link = productElement.findElement(PRODUCT_LINK);
            return link.getAttribute("href");
        } catch (Exception e) {
            return "";
        }
    }


    public String getPrice() {
        try {
            WebElement priceElement = productElement.findElement(PRODUCT_PRICE);
            return priceElement.getText().trim();
        } catch (Exception e) {
            return "Цена не указана";
        }
    }

    public String getDescription() {
        try {
            WebElement descElement = productElement.findElement(PRODUCT_DESCRIPTION);
            String desc = descElement.getText().trim();
            if (desc.startsWith("\"") && desc.endsWith("\"")) {
                desc = desc.substring(1, desc.length() - 1);
            }
            return desc;
        } catch (Exception e) {
            return "";
        }
    }


    public void addToCart() {
        try {
            WebElement cartButton = productElement.findElement(ADD_TO_CART_BUTTON);
            System.out.println("Добавление в корзину: " + getName());
            System.out.println("Onclick: " + cartButton.getAttribute("onclick"));

            cartButton.click();
            System.out.println("Товар добавлен в корзину");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        } catch (Exception e) {
            System.out.println("Ошибка добавления в корзину: " + e.getMessage());
        }
    }

    public void addToWishlist() {
        try {
            WebElement wishlistButton = productElement.findElement(ADD_TO_WISHLIST_BUTTON);
            String title = wishlistButton.getAttribute("data-original-title");
            System.out.println("Добавление в закладки: " + getName());
            System.out.println("Кнопка: " + (title != null ? title : "В закладки"));

            wishlistButton.click();
            System.out.println("Товар добавлен в закладки");

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        } catch (Exception e) {
            System.out.println("Ошибка добавления в закладки: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return String.format("Product{id='%s', name='%s', price='%s'}",
                getId(), getName(), getPrice());
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return getId().equals(product.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}