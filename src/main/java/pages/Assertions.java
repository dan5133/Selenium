package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Assertions {

    By errorMessage = By.cssSelector("[data-test='error']");
    By inventoryContainer = By.id("inventory_container");
    By orderConfirmation = By.cssSelector(".complete-header");
    By cartBadge = By.className("shopping_cart_badge");
    By loginLogo = By.className("login_logo");

    private WebDriverWait getWait(int seconds) {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds));
    }

    public boolean isInventoryPageDisplayed() {
        getWait(10).until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
        return DriverFactory.getDriver().findElement(inventoryContainer).isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        getWait(10).until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return DriverFactory.getDriver().findElement(errorMessage).isDisplayed();
    }

    public boolean OrderConfirmationMessage() {
        getWait(10).until(ExpectedConditions.visibilityOfElementLocated(orderConfirmation));
        return DriverFactory.getDriver().findElement(orderConfirmation).isDisplayed();
    }

    public boolean isLoginPageDisplayed() {
        getWait(10).until(ExpectedConditions.visibilityOfElementLocated(loginLogo));
        return DriverFactory.getDriver().findElement(loginLogo).isDisplayed();
    }

    public String getCartItemCount() {
        getWait(5).until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return DriverFactory.getDriver().findElement(cartBadge).getText();
    }

    public boolean isCartEmpty() {
        return DriverFactory.getDriver().findElements(cartBadge).isEmpty();
    }

    public void OrderHistoryLink() {
        DriverFactory.getDriver().findElement(inventoryContainer).isDisplayed();
    }

    public boolean inValidCredentialsMessage() {
        return DriverFactory.getDriver().findElement(errorMessage).isDisplayed();
    }
}
