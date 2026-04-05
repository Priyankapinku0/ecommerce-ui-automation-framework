package com.retail.automation.pages;

import com.retail.automation.base.BasePage;
import com.retail.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final By HOME_LOGO = By.cssSelector("div.logo img");
    private static final By PRODUCTS_MENU = By.xpath("//a[contains(@href,'/products')]");
    private static final By CART_MENU = By.xpath("//a[contains(@href,'/view_cart')]");
    private static final By FIRST_VIEW_PRODUCT = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private static final By HOME_BANNER_TEXT = By.xpath("//*[contains(text(),'Full-Fledged practice website for Automation Engineers')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageVisible() {
        return isDisplayed(HOME_LOGO) && isDisplayed(HOME_BANNER_TEXT);
    }

    public ProductsPage clickProducts() {
        click(PRODUCTS_MENU);
        WaitUtils.waitForUrlContains(driver, "/products");
        return new ProductsPage(driver);
    }

    public CartPage clickCart() {
        click(CART_MENU);
        WaitUtils.waitForUrlContains(driver, "/view_cart");
        return new CartPage(driver);
    }

    public ProductDetailsPage openFirstProductDetails() {
        scrollIntoView(FIRST_VIEW_PRODUCT);
        click(FIRST_VIEW_PRODUCT);
        WaitUtils.waitForUrlContains(driver, "/product_details/");
        return new ProductDetailsPage(driver);
    }
}
