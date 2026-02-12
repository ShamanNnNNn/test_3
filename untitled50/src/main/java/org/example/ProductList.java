package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductList {
    private final WebDriver driver;
    private final List<Product> products;

    private static final By PRODUCT_CONTAINERS = By.cssSelector(".product-layout .product-thumb");

    public ProductList(WebDriver driver) {
        this.driver = driver;
        this.products = new ArrayList<>();
        refresh();
    }

    public void refresh() {
        products.clear();
        List<WebElement> productElements = driver.findElements(PRODUCT_CONTAINERS);

        for (int i = 0; i < productElements.size(); i++) {
            products.add(new Product(driver, productElements.get(i), i + 1));
        }
    }

    public Product get(int index) {
        if (index >= 0 && index < products.size()) {
            return products.get(index);
        }
        throw new IndexOutOfBoundsException("Товар с индексом " + index + " не найден");
    }

    public Optional<Product> findByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst();
    }

    public Optional<Product> findById(String id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Product> findAllByName(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public int size() {
        return products.size();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public void addFirstToCart() {
        if (!products.isEmpty()) {
            products.get(0).addToCart();
        }
    }

    public void printAll() {
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            System.out.printf("%2d. %-30s | ID: %-4s | Цена: %s%n",
                    i + 1,
                    truncate(p.getName(), 30),
                    p.getId(),
                    p.getPrice());
        }
    }

    private String truncate(String str, int length) {
        if (str.length() <= length) return str;
        return str.substring(0, length - 3) + "...";
    }
}