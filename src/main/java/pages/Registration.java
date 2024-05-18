package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class Registration {
    private WebDriver driver;
    By email = By.id("email");
    By sumbit = By.xpath("//button[normalize-space()='Submit']");
    By businessName = By.id("businessName");
    By confirmEmail = By.id("confirmEmail");
    By password = By.id("password");
    By submitBtn = By.cssSelector(".btn--pink");
    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By address = By.id("addressLine1");
    By town = By.id("town");
    By postCode = By.id("PostalCode");
    By telephoneNo = By.id("telephone");
    By emailFieldValidation = By.cssSelector("span[data-validate-field='email']");

    public Registration(WebDriver driver) {
        this.driver = driver;
    }

    public String generateRandomString(int length) {
        int leftLimit = 97;
        int rightLimit = 122;
        Random random = new Random();
        StringBuilder buffer = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomInt = leftLimit + (int) (random.nextFloat() * (rightLimit - leftLimit + 1));
            buffer.append((char) randomInt);
        }

        return buffer.toString();
    }

    public void choosePersonalAccount() throws InterruptedException {
        System.out.println("user is choosing to create personal account");
        driver.findElement(By.xpath("//div[@class='user-login-link show-for-large']//a[@href='register'][normalize-space()='Register']")).click();
    }

    public void registerPersonal() throws Exception {
        String randomString = generateRandomString(8);
        driver.findElement(By.id("business-personal-personal")).click();
        driver.findElement(By.id("business-personal-personal")).click();
        driver.findElement(By.id("email")).click();

        driver.findElement(email).sendKeys(randomString + "@parktest.co.uk");
        driver.findElement(By.id("confirmEmail")).click();
        driver.findElement(By.id("confirmEmail")).sendKeys(randomString + "@parktest.co.uk");
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("Password@123");
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn--pink")));
        driver.findElement(By.cssSelector(".btn--pink")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.name("_createuser_WAR_accountsuiteportlet_prefixId")));
        driver.findElement(By.name("_createuser_WAR_accountsuiteportlet_prefixId")).click();
        {
            WebElement dropdown = driver.findElement(By.xpath("//select[@id='title']"));
            dropdown.findElement(By.xpath("//option[. = 'Mr']")).click();
        }
        driver.findElement(By.id("firstName")).click();
        driver.findElement(By.id("firstName")).sendKeys(randomString);
        driver.findElement(By.id("lastName")).click();
        driver.findElement(By.id("lastName")).sendKeys(randomString);

        WebElement birthDayDropdown = driver.findElement(By.id("birthDay"));
        selectDropdownByIndex(birthDayDropdown, 6); // Select the 5th option in the day dropdown

        WebElement birthMonthDropdown = driver.findElement(By.id("birthMonth"));
        selectDropdownByIndex(birthMonthDropdown, 2); // Select the 6th option in the month dropdown

        WebElement birthYearDropdown = driver.findElement(By.id("birthYear"));
        selectDropdownByIndex(birthYearDropdown, 11); // Select the 10th option in the year dropdown
        wait.until(ExpectedConditions.elementToBeClickable(By.id("create")));
        driver.findElement(By.id("create")).click();
        driver.findElement(By.cssSelector(".address-search-label:nth-child(2)")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("addressLine1")).click();
        driver.findElement(By.id("addressLine1")).sendKeys("332 charles street");
        Thread.sleep(2000);
        driver.findElement(By.id("town")).click();
        driver.findElement(By.id("town")).sendKeys("Liverpool");
        driver.findElement(By.id("PostalCode")).click();
        driver.findElement(By.id("PostalCode")).sendKeys("WS1 3HR");
        driver.findElement(By.id("telephone")).click();
        driver.findElement(By.id("telephone")).sendKeys("07480135694");
        driver.findElement(By.id("marketingOptOut")).click();
        driver.findElement(By.cssSelector(".btn--pink")).click();
    }

    public void selectDropdownByIndex(WebElement dropdownElement, int index) {
        Select dropdown = new Select(dropdownElement);
        dropdown.selectByIndex(index);
    }

    public void chooseBusinessAccount() {
        System.out.println("user is choosing to create business account");
    }

    public void Submit() throws InterruptedException {

        Thread.sleep(2000);
        driver.findElement(sumbit).click();
    }

    public void     registerBusiness() throws Exception {
        String randomString = generateRandomString(8);
        driver.findElement(By.linkText("Register")).click();
        //Thread.sleep(2000);
        driver.findElement(By.xpath("//span[normalize-space()='Business or Organisation']")).click();

        //driver.findElement(businessName).click();
        driver.findElement(businessName).sendKeys(randomString);
        driver.findElement(email).click();
        driver.findElement(email).sendKeys(randomString + "@parktest.co.uk");
        driver.findElement(By.cssSelector(".form-group:nth-child(4) .mandatory")).click();
        driver.findElement(confirmEmail).sendKeys(randomString + "@parktest.co.uk");
        driver.findElement(password).sendKeys("Password@123");
        driver.findElement(submitBtn).click();
        {
            WebElement element = driver.findElement(By.cssSelector(".btn--pink"));
            Actions builder = new Actions(driver);
            builder.moveToElement(element).perform();
        }
        //driver.findElement(By.id("title")).click();
        {
            WebElement dropdown = driver.findElement(By.id("title"));
            dropdown.findElement(By.xpath("//option[. = 'Mr']")).click();
        }
        driver.findElement(firstName).click();
        driver.findElement(firstName).sendKeys(randomString);
        driver.findElement(lastName).click();
        driver.findElement(lastName).sendKeys("deo");
        WebElement birthDayDropdown = driver.findElement(By.id("birthDay"));
        selectDropdownByIndex(birthDayDropdown, 4); // Select the 5th option in the day dropdown

        WebElement birthMonthDropdown = driver.findElement(By.id("birthMonth"));
        selectDropdownByIndex(birthMonthDropdown, 5); // Select the 6th option in the month dropdown

        WebElement birthYearDropdown = driver.findElement(By.id("birthYear"));
        selectDropdownByIndex(birthYearDropdown, 10);
        driver.findElement(By.cssSelector(".address-search-label:nth-child(2)")).click();
        //driver.findElement(address).click();
        driver.findElement(address).sendKeys("135 shelley avenue");
        Thread.sleep(2000);
        driver.findElement(town).click();
        driver.findElement(town).sendKeys("Manchester");
        driver.findElement(postCode).click();
        driver.findElement(postCode).sendKeys("E13 9BW");
        driver.findElement(telephoneNo).click();
        driver.findElement(telephoneNo).sendKeys("07845777104");
        driver.findElement(submitBtn).click();
    }

    public boolean personalRegistrationFieldValidation() throws InterruptedException {
        Thread.sleep(2000);
        return driver.findElement(emailFieldValidation).isDisplayed();

    }

    public void invalidRegistration() throws InterruptedException {
        driver.get(("https://uaterp.highstreetvouchers.com/register"));
        Duration timeout = Duration.ofSeconds(10);
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")));
        driver.findElement(By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")).click();
    }

}
