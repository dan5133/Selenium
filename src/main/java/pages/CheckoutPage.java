package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    By cartIcon = By.className("shopping_cart_link");
    By checkoutBtn = By.id("checkout");
    By finishBtn = By.id("finish");
    By removeBtn = By.cssSelector(".cart_button");

    private WebDriverWait getWait() {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
    }

    public void goToCart() {
        DriverFactory.getDriver().findElement(cartIcon).click();
    }

    public void proceedToCheckout() {
        getWait().until(ExpectedConditions.elementToBeClickable(checkoutBtn));
        DriverFactory.getDriver().findElement(checkoutBtn).click();
    }

    public void finishCheckout() {
        getWait().until(ExpectedConditions.elementToBeClickable(finishBtn));
        DriverFactory.getDriver().findElement(finishBtn).click();
    }

    public void removeItemFromCart() {
        getWait().until(ExpectedConditions.elementToBeClickable(removeBtn));
        DriverFactory.getDriver().findElement(removeBtn).click();
    }
}
