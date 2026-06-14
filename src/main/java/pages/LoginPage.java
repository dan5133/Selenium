package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    By userDetails = By.id("user-name");
    By passwordDetails = By.id("password");
    By loginButton = By.id("login-button");

    public void LoginToProfile(String username, String password) {
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(userDetails));

        DriverFactory.getDriver().findElement(userDetails).clear();
        DriverFactory.getDriver().findElement(userDetails).sendKeys(username);

        DriverFactory.getDriver().findElement(passwordDetails).clear();
        DriverFactory.getDriver().findElement(passwordDetails).sendKeys(password);

        DriverFactory.getDriver().findElement(loginButton).click();
    }
}
