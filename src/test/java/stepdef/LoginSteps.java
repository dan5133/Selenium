package stepdef;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.Assertions;
import pages.LoginPage;

import java.time.Duration;

public class LoginSteps {

    private final LoginPage login = new LoginPage(DriverFactory.getDriver());
    private final PhysicalProducts products = new PhysicalProducts(DriverFactory.getDriver());
    private final CardDetails card = new CardDetails(DriverFactory.getDriver());
    private final Assertions assertions = new Assertions(DriverFactory.getDriver());

    @Given("user is logging into profile with saved card")
    public void user_is_logging_into_profile_with_saved_card() {
        DriverFactory.getDriver().get("https://uaterp.highstreetvouchers.com/");
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")));
        DriverFactory.getDriver().findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
        login.LoginToProfile("jratgiuq@parktest.co.uk", "Password@123");

    }

    @When("user choose to buy L2S voucher with saved card")
    public void user_choose_to_buy_l2s_voucher_with_saved_card() throws Exception {
        products.Physicalcardwithsavedcard();
    }

    @Then("user should get confirmation of the order")
    public void user_should_get_confirmation_of_the_order() {
        Assert.assertTrue(assertions.OrderConfirmationMessage());
    }


    @Given("user is logged into profile")
    public void user_is_logged_into_profile() {
        DriverFactory.getDriver().get("https://uaterp.highstreetvouchers.com/");
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")));
        DriverFactory.getDriver().findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
        login.LoginToProfile("zyybeiiq@parktest.co.uk", "Password@123");
    }

    @Given("choose to buy L2S with free greeting card")
    public void choose_to_buy_l2s_with_free_greeting_card() throws Exception {
        products.FreeGreetingsCard();
    }

    @When("user pay for flexi cash")
    public void user_pay_for_flexi_cash() throws InterruptedException {
        card.enterCardDetails("4444333322221111", "321");
    }

    @Given("choose to buy L2S with paid greeting card")
    public void choose_to_buy_l2s_with_paid_greeting_card() throws Exception {
        products.PaidGreetingCard();
    }

    @When("user choose to buy L2S holiday gift card")
    public void user_choose_to_buy_l2s_holiday_gift_card() throws Exception {
        products.HolidayGiftCard();
    }

    @Given("user choose to buy Next gift card")
    public void user_choose_to_buy_next_gift_card() throws InterruptedException {
        products.BuyNextGiftCard();
    }

    @When("user click on order history")
    public void user_click_on_order_history() throws InterruptedException {
        products.OrderHistory();
    }


    @Then("user should be able to see the order history")
    public void user_should_be_able_to_see_the_order_history() {
        assertions.OrderHistoryLink();
    }

}
