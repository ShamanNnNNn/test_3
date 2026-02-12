package org.example.tests;

import org.example.MainPage;
import org.example.Product;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Order(1)
    @DisplayName("iPhone и MacBook - добавление в корзину")
    void testIphoneAndMacbookAddToCart() {

        MainPage.ProductItem iphone = mainPage.getIphone();
        MainPage.ProductItem macbook = mainPage.getMacbook();

        iphone.addToCart();
        macbook.addToCart();

        assertEquals("40", iphone.getId(), "ID iPhone должен быть 40");
        assertEquals("43", macbook.getId(), "ID MacBook должен быть 43");
        assertTrue(iphone.getName().contains("iPhone"));
        assertTrue(macbook.getName().contains("MacBook"));

        System.out.println("Тест 1 завершен успешно");
    }

    @Test
    @Order(2)
    @DisplayName("iPhone и Apple Cinema - добавление в закладки")
    void testIphoneAndAppleCinemaAddToWishlist() {

        MainPage.ProductItem iphone = mainPage.getIphone();
        MainPage.ProductItem appleCinema = mainPage.getAppleCinema();

        iphone.addToWishlist();
        appleCinema.addToWishlist();

        assertEquals("40", iphone.getId());
        assertEquals("42", appleCinema.getId());
        assertTrue(iphone.isDisplayed());
        assertTrue(appleCinema.isDisplayed());

        System.out.println("Тест 2 завершен успешно");
    }

    @Test
    @Order(3)
    @DisplayName("MacBook и Canon - добавление в сравнение")
    void testMacbookAndCanonAddToCompare() {

        MainPage.ProductItem macbook = mainPage.getMacbook();
        MainPage.ProductItem canon = mainPage.getCanon();

        macbook.addToCompare();
        canon.addToCompare();

        assertEquals("43", macbook.getId());
        assertEquals("30", canon.getId());
        assertNotNull(macbook.getPrice());
        assertNotNull(canon.getPrice());

        System.out.println("Тест 3 завершен успешно");
    }

    @Test
    @Order(4)
    @DisplayName("Apple Cinema и Canon - переход на страницы товаров")
    void testAppleCinemaAndCanonOpenProductPages() {

        MainPage.ProductItem appleCinema = mainPage.getAppleCinema();
        MainPage.ProductItem canon = mainPage.getCanon();

        String currentUrl = driver.getCurrentUrl();
        appleCinema.clickOnName();
        assertTrue(driver.getCurrentUrl().contains("product_id=42"));
        driver.navigate().back();

        canon.clickOnName();
        assertTrue(driver.getCurrentUrl().contains("product_id=30"));

        System.out.println("Тест 4 завершен успешно");
    }
    @Test
    @Order(5)
    @DisplayName("Добавление MacBook в закладки")
    void testAddMacbookToWishlist() {

        MainPage.ProductItem macbook = mainPage.getMacbook();

        assertNotNull(macbook);
        assertTrue(macbook.getName().contains("MacBook"));
        assertEquals("43", macbook.getId());

        macbook.addToWishlist();

        System.out.println("Тест 5 завершен умпешно");
    }
}
