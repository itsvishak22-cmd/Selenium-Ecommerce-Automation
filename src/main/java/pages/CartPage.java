package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {

    WebDriver driver;

    By pageTitle = By.className("title");
    By cartItems = By.className("cart_item");
    By itemNames = By.className("inventory_item_name");
    By removeBackpack = By.id("remove-sauce-labs-backpack");
    By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }

    public String getFirstItemName() {
        List<WebElement> names = driver.findElements(itemNames);
        return names.get(0).getText();
    }

    public void removeBackpack() {
        driver.findElement(removeBackpack).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}