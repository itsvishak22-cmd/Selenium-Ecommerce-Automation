package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest {

    WebDriver driver;
    ProductsPage productsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void productsPageLoadsTest() {
        Assert.assertEquals(productsPage.getTitle(), "Products");
        Assert.assertEquals(productsPage.getProductCount(), 6);
    }

    @Test
    public void addToCartTest() {
        productsPage.addBackpackToCart();
        Assert.assertEquals(productsPage.getCartCount(), 1);
    }

    @Test
    public void removeFromCartTest() {
        productsPage.addBackpackToCart();
        productsPage.removeBackpackFromCart();
        Assert.assertEquals(productsPage.getCartCount(), 0);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}