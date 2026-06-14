package pages;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {

    By addToCartBtn = By.cssSelector(".btn_primary.btn_inventory");
    By sortDropdown = By.className("product_sort_container");
    By productNames = By.className("inventory_item_name");
    By productPrices = By.className("inventory_item_price");
    By burgerMenu = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");

    private WebDriverWait getWait() {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));
    }

    public void addFirstProductToCart() {
        getWait().until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        DriverFactory.getDriver().findElement(addToCartBtn).click();
    }

    public void addSecondProductToCart() {
        getWait().until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        List<WebElement> buttons = DriverFactory.getDriver().findElements(addToCartBtn);
        buttons.get(0).click();
    }

    public void sortByPriceLowToHigh() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(DriverFactory.getDriver().findElement(sortDropdown)).selectByValue("lohi");
    }

    public void sortByPriceHighToLow() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(DriverFactory.getDriver().findElement(sortDropdown)).selectByValue("hilo");
    }

    public void sortByNameAToZ() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(DriverFactory.getDriver().findElement(sortDropdown)).selectByValue("az");
    }

    public void sortByNameZToA() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(DriverFactory.getDriver().findElement(sortDropdown)).selectByValue("za");
    }

    public List<String> getProductNames() {
        getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));
        return DriverFactory.getDriver().findElements(productNames)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices));
        return DriverFactory.getDriver().findElements(productPrices)
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public void logout() throws InterruptedException {
        getWait().until(ExpectedConditions.elementToBeClickable(burgerMenu));
        DriverFactory.getDriver().findElement(burgerMenu).click();
        getWait().until(ExpectedConditions.elementToBeClickable(logoutLink));
        DriverFactory.getDriver().findElement(logoutLink).click();
    }
}
