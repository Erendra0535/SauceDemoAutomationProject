package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;
	By menuBtn = By.xpath("//button[text()=\"Open Menu\"]");
    By logoutLink = By.xpath("//a[@id=\"logout_sidebar_link\"]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void clickMenu() {
        driver.findElement(menuBtn).click();
    }

    public void logout() {
        driver.findElement(logoutLink).click();
    }

}
