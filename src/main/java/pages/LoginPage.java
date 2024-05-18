package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;

    By userDetails = By.id("login-email");
    By passwordDetails = By.id("login-password");



    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void LoginToProfile(String username, String password) {
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(userDetails).sendKeys(username);
        driver.findElement(passwordDetails).sendKeys(password);
        driver.findElement(passwordDetails).sendKeys(Keys.ENTER);
    }
}
