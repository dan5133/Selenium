package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Assertions {
    private final WebDriver driver;
    By logoutBtn = By.cssSelector("a[href='c/portal/logout']");
    By invalidCredential = By.xpath("//div[contains(@class, 'alert')]");
    By forgotPassword = By.xpath("//span[contains(@class,'taglib-text')]");
    By orderConfirmation = By.xpath("//h1[@class='ux-order-confirmation__title no-margin']");
    By MaximumOrderError = By.xpath("//div[@class='alert alert-error']");
    By MinimumOrderError = By.xpath("//div[@class='alert alert-error']");
    By doNotRefreshThePage = By.xpath("//p[@class='font-semibold text-lg text-blue-800 p-0 m-0']");
    By noSavedCards = By.xpath("//p[normalize-space()='You do not have any saved cards to manage.']");
    By OrderStatus = By.xpath("//div[normalize-space()='Order Status']");
    By bulkOrderConfirmation = By.xpath("//*[@id=\"app\"]/main/div/div/div/p[1]");
    By bulkOrderError = By.xpath("//*[@id=\"app\"]/main/div/div[1]/div[2]/form/div[1]/p");
    By cardError = By.xpath("//*[@id=\"cardNumber-fieldset-inner\"]/div[4]");


    public Assertions(WebDriver driver){
        this.driver = driver;
    }

    public boolean CardError(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardError));
        return driver.findElement(cardError).isDisplayed();

    }
    public boolean BulkOrderErrorMessage(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(bulkOrderError));
        return driver.findElement(bulkOrderError).isDisplayed();    }
    public boolean BulkOrderConfirmation(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(bulkOrderConfirmation));
        return driver.findElement(bulkOrderConfirmation).isDisplayed();
    }
    public void OrderHistoryLink(){
        driver.findElement(OrderStatus).isDisplayed();
    }
    public boolean isLogoutBtnDisplayed (){
        return driver.findElement(logoutBtn).isEnabled();
    }
    public boolean inValidCredentialsMessage(){
        return driver.findElement(invalidCredential).isDisplayed();
    }
    public boolean forgotPasswordMessage(){return driver.findElement(forgotPassword).isDisplayed();}
    public boolean OrderConfirmationMessage(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmation));
        return driver.findElement(orderConfirmation).isDisplayed();}
    public boolean MaximumOrderMessage(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(MaximumOrderError));
        return DriverFactory.getDriver().findElement(MaximumOrderError).isDisplayed();
    }

    public boolean doNotRefreshPage(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(doNotRefreshThePage));
        return DriverFactory.getDriver().findElement(doNotRefreshThePage).isDisplayed();
    }
    public boolean MinimumOrderMessage(){
        return driver.findElement(MinimumOrderError).isDisplayed();
    }
    public boolean NoSaveCards(){
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(noSavedCards));
        return DriverFactory.getDriver().findElement(noSavedCards).isDisplayed();

    }
}
