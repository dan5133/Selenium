package stepdef;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Assertions;
import pages.InventoryPage;
import pages.LoginPage;
import util.ConfigReader;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final InventoryPage inventory = new InventoryPage();
    private final Assertions assertions = new Assertions();

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        DriverFactory.getDriver().get(ConfigReader.getProperty("url"));
    }

    @Given("user is logged in")
    public void user_is_logged_in() {
        DriverFactory.getDriver().get(ConfigReader.getProperty("url"));
        loginPage.LoginToProfile(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        loginPage.LoginToProfile(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );
    }

    @When("user logs in with locked out account")
    public void user_logs_in_with_locked_out_account() {
        loginPage.LoginToProfile(
                ConfigReader.getProperty("locked.username"),
                ConfigReader.getProperty("password")
        );
    }

    @When("user clicks logout")
    public void user_clicks_logout() throws InterruptedException {
        inventory.logout();
    }

    @Then("user should be on the inventory page")
    public void user_should_be_on_the_inventory_page() {
        Assert.assertTrue(assertions.isInventoryPageDisplayed());
    }

    @Then("user should see invalid credentials error")
    public void user_should_see_invalid_credentials_error() {
        Assert.assertTrue(assertions.isErrorMessageDisplayed());
    }

    @Then("user should be returned to the login page")
    public void user_should_be_returned_to_the_login_page() {
        Assert.assertTrue(assertions.isLoginPageDisplayed());
    }
}
