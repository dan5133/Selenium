package stepdef;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.jetbrains.annotations.NotNull;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;

import java.time.Duration;


public class RegistrationSteps {
    private final Registration registration = new Registration(DriverFactory.getDriver());
    private final CardDetails card = new CardDetails(DriverFactory.getDriver());
    private final Assertions assertion = new Assertions(DriverFactory.getDriver());

    private final PhysicalProducts product = new PhysicalProducts(DriverFactory.getDriver());

    @Given("user is on home page")
    public void user_is_on_home_page() {
        DriverFactory.getDriver().get("https://uaterp.highstreetvouchers.com/");
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")));
        DriverFactory.getDriver().findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
    }

    @Given("choose to create personal account")
    public void choose_to_create_personal_account() throws Exception {
        registration.choosePersonalAccount();
    }

    @When("user enter details for personal account")
    public void user_enter_details_for_personal_account() throws Exception {
        registration.registerPersonal();
    }

    @Then("user is able to create personal account")
    public void user_is_able_to_create_personal_account() {
        Assert.assertTrue(assertion.isLogoutBtnDisplayed());

    }

    @Given("choose to create business account")
    public void choose_to_create_business_account() {
        registration.chooseBusinessAccount();
    }

    @When("user enter details for business account")
    public void user_enter_details_for_business_account() throws Exception {
        registration.registerBusiness();
    }

    @Then("user is able to create business account")
    public void user_is_able_to_create_business_account() {
        Assert.assertTrue(assertion.isLogoutBtnDisplayed());
    }

    @When("user try to submit form without entering details")
    public void user_try_to_submit_form_without_entering_details() throws InterruptedException {
        Thread.sleep(2000);
        registration.Submit();
    }


    @Then("message should display please enter valid details")
    public void message_should_display_please_enter_valid_details() throws InterruptedException {
        registration.personalRegistrationFieldValidation();

    }

    @Given("user is on the home page")
    public void user_is_on_the_home_page() throws InterruptedException {
        registration.invalidRegistration();
    }

    @Given("choose to create the personal account")
    public void choose_to_create_the_personal_account() {
        System.out.println("user is registering for personal account");
    }

    @When("user places an order for {int} pounds")
    public void user_places_an_order_for_pounds(int orderAmount) throws Exception {
        switch (orderAmount) {
            case 5000:
                product.L2SGiftVoucherSuccessfulPaymentPersonal();
                card.enterCardDetails("4444333322221111", "321");
                break;
            case 5100:
                product.L2SMaximumUnSuccessfulOrderPersonal();
                break;
            case 5:
                product.L2SMinimumUnsuccessfulOrder();
                break;
            case 10000:
                product.L2SGiftVoucherSuccessfulPaymentBusiness();
                card.enterCardDetails("4444333322221111", "321");
                break;
            case 10100:
                product.L2SMaximumUnSuccessfulOrderBusiness();
                break;
            default:
                System.out.println("please provide correct value");
        }
    }


    @When("user places an order for L2S voucher")
    public void user_places_an_order_for_l2s_voucher() throws Exception {
        product.L2SGiftVoucherSuccessfulPaymentPersonal();
    }

    @When("user enter details for challenging master or visa card")
    public void user_enter_details_for_challenging_master_or_visa_card() throws InterruptedException {
        card.enterCardDetails("4242424242424242", "321");
    }

    @Then("user should see the {string} on the screen")
    public void user_should_see_the_on_the_screen(String string) {
        Assert.assertTrue(assertion.doNotRefreshPage());
    }

    @Then("user gets the confirmation on the screen on the screen")
    public void user_gets_the_confirmation_on_the_screen_on_the_screen() {
        Assert.assertTrue(assertion.OrderConfirmationMessage());
    }

    @Then("user gets the maximum amount error message on the screen on the screen")
    public void user_gets_the_maximum_amount_error_message_on_the_screen_on_the_screen() {
        Assert.assertTrue(assertion.MaximumOrderMessage());
    }

    @Then("user gets the minimum amount error message on the screen on the screen")
    public void user_gets_the_minimum_amount_error_message_on_the_screen_on_the_screen() {
        Assert.assertTrue(assertion.MinimumOrderMessage());
    }
}

