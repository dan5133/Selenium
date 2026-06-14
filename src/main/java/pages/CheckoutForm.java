package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutForm {

    By firstNameField = By.id("first-name");
    By lastNameField = By.id("last-name");
    By zipField = By.id("postal-code");
    By continueBtn = By.id("continue");

    public void enterCheckoutDetails(String firstName, String lastName, String zip) {
        new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        DriverFactory.getDriver().findElement(firstNameField).sendKeys(firstName);
        DriverFactory.getDriver().findElement(lastNameField).sendKeys(lastName);
        DriverFactory.getDriver().findElement(zipField).sendKeys(zip);
        DriverFactory.getDriver().findElement(continueBtn).click();
    }
}
