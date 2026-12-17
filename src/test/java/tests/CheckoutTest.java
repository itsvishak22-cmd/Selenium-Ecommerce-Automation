package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void initPages() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        productsPage.addBackpackToCart();
        productsPage.openCart();
        cartPage.clickCheckout();
    }

    @Test
    public void completeOrderTest() {
        checkoutPage.enterInfo("Test", "User", "560001");
        checkoutPage.clickContinue();
        Assert.assertEquals(checkoutPage.getTitle(), "Checkout: Overview");
        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getTitle(), "Checkout: Complete!");
        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!");
    }

    @Test
    public void emptyFirstNameShowsErrorTest() {
        checkoutPage.enterInfo("", "User", "560001");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"));
    }

    @Test
    public void emptyPostalCodeShowsErrorTest() {
        checkoutPage.enterInfo("Test", "User", "");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"));
    }
}