package stepDefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.ProductPage;
import testBase.BaseClass;

public class StepDefinitions {
	LoginPage loginPage = new LoginPage(BaseClass.driver);
    HomePage homePage = new HomePage(BaseClass.driver);
    ProductPage productPage = new ProductPage(BaseClass.driver);

    @When("User logs in with {string} and {string}")
    public void user_logs_in_with_and(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("User should see products page")
    public void user_should_see_products_page() {
        Assert.assertTrue(BaseClass.driver.getCurrentUrl().contains("inventory.html"));
    }

    @When("User adds {string} to cart")
    public void user_adds_to_cart(String product) {
        productPage.addProduct(product);
    }

    @Then("Product {string} should be in cart")
    public void product_should_be_in_cart(String product) {
        Assert.assertTrue(productPage.isProductInCart(product));
    }

    @When("User logs out")
    public void user_logs_out() {
        homePage.clickMenu();
        homePage.logout();
    }

    @Then("User should be on login page")
    public void user_should_be_on_login_page() {
        Assert.assertTrue(BaseClass.driver.getCurrentUrl().contains("saucedemo.com/v1/"));
    }
 

}
