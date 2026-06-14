package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;

public class LoginPage {

    By userDetails = By.id("user-name");
    By passwordDetails = By.id("password");
    By loginButton = By.id("login-button");

    public void LoginToProfile(String username, String password) {
        DriverFactory.getDriver().findElement(userDetails).sendKeys(username);
        DriverFactory.getDriver().findElement(passwordDetails).sendKeys(password);
        DriverFactory.getDriver().findElement(loginButton).click();
    }
}
