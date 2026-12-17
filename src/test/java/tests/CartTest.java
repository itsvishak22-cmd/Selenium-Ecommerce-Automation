package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    ProductsPage productsPage;
    CartPage cartPage;

    @BeforeMethod
    public void initPages() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void addedProductShowsInCartTest() {
        productsPage.addBackpackToCart();
        productsPage.openCart();
        Assert.assertEquals(cartPage.getTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getItemCount(), 1);
        Assert.assertEquals(cartPage.getFirstItemName(), "Sauce Labs Backpack");
    }

    @Test
    public void removeProductFromCartPageTest() {
        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.removeBackpack();
        Assert.assertEquals(cartPage.getItemCount(), 0);
    }
}