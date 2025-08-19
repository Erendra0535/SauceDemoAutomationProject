package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addProduct(String productName) {
        // Example: Sauce Labs Backpack -> id=add-to-cart-sauce-labs-backpack
//        String formattedName = productName.toLowerCase().replace(" ", "-");
//        By addBtn = By.id("add-to-cart-" + formattedName);
//        driver.findElement(addBtn).click();
        String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button";
        driver.findElement(By.xpath(xpath)).click();	
    }

    public boolean isProductInCart(String productName) {
        driver.findElement(By.className("shopping_cart_link")).click();
        return driver.getPageSource().contains(productName);
    }

}
