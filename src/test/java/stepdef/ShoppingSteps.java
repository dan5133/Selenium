package stepdef;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.Assertions;
import pages.CheckoutForm;
import pages.CheckoutPage;
import pages.InventoryPage;

import java.util.List;

public class ShoppingSteps {

    private final InventoryPage inventory = new InventoryPage();
    private final CheckoutPage checkout = new CheckoutPage();
    private final CheckoutForm checkoutForm = new CheckoutForm();
    private final Assertions assertions = new Assertions();

    @When("user adds a product to the cart")
    public void user_adds_a_product_to_the_cart() {
        inventory.addFirstProductToCart();
    }

    @When("user adds another product to the cart")
    public void user_adds_another_product_to_the_cart() {
        inventory.addSecondProductToCart();
    }

    @When("user removes the product from the cart")
    public void user_removes_the_product_from_the_cart() {
        checkout.goToCart();
        checkout.removeItemFromCart();
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        checkout.goToCart();
        checkout.proceedToCheckout();
    }

    @When("user enters checkout details")
    public void user_enters_checkout_details() {
        checkoutForm.enterCheckoutDetails("Test", "User", "EC1A 1BB");
        checkout.finishCheckout();
    }

    @Then("order confirmation should be displayed")
    public void order_confirmation_should_be_displayed() {
        Assert.assertTrue(assertions.OrderConfirmationMessage());
    }

    @Then("cart should show correct item count")
    public void cart_should_show_correct_item_count() {
        Assert.assertEquals("2", assertions.getCartItemCount());
    }

    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {
        Assert.assertTrue(assertions.isCartEmpty());
    }

    @When("user sorts products by price low to high")
    public void user_sorts_products_by_price_low_to_high() {
        inventory.sortByPriceLowToHigh();
    }

    @When("user sorts products by price high to low")
    public void user_sorts_products_by_price_high_to_low() {
        inventory.sortByPriceHighToLow();
    }

    @When("user sorts products by name A to Z")
    public void user_sorts_products_by_name_a_to_z() {
        inventory.sortByNameAToZ();
    }

    @Then("products should be displayed in ascending price order")
    public void products_should_be_displayed_in_ascending_price_order() {
        List<Double> prices = inventory.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1));
        }
    }

    @Then("products should be displayed in alphabetical order")
    public void products_should_be_displayed_in_alphabetical_order() {
        List<String> names = inventory.getProductNames();
        for (int i = 0; i < names.size() - 1; i++) {
            Assert.assertTrue(names.get(i).compareToIgnoreCase(names.get(i + 1)) <= 0);
        }
    }
}
