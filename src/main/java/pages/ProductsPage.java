package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    By pageTitle = By.className("title");
    By productItems = By.className("inventory_item");
    By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By removeBackpack = By.id("remove-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By cartLink = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    public void addBackpackToCart() {
        driver.findElement(addBackpack).click();
    }

    public void removeBackpackFromCart() {
        driver.findElement(removeBackpack).click();
    }

    public int getCartCount() {
        List<?> badge = driver.findElements(cartBadge);
        if (badge.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(driver.findElement(cartBadge).getText());
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }
}