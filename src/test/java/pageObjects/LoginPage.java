package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	 WebDriver driver;

	    By username = By.xpath("//input[@id='user-name']");
	    By password = By.xpath("//input[@id='password']");
	    By loginBtn = By.xpath("//input[@id='login-button']");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterUsername(String uname) {
	        driver.findElement(username).sendKeys(uname);
	    }

	    public void enterPassword(String pwd) {
	        driver.findElement(password).sendKeys(pwd);
	    }

	    public void clickLogin() {
	        driver.findElement(loginBtn).click();
	    }

}
