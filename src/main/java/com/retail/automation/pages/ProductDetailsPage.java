package com.retail.automation.pages;

import com.retail.automation.base.BasePage;
import com.retail.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private static final By PRODUCT_NAME = By.cssSelector("div.product-information h2");
    private static final By PRODUCT_CATEGORY = By.xpath("//div[@class='product-information']/p");
    private static final By PRODUCT_PRICE = By.xpath("//div[@class='product-information']//span/span");
    private static final By AVAILABILITY = By.xpath("//b[contains(text(),'Availability')]");
    private static final By CONDITION = By.xpath("//b[contains(text(),'Condition')]");
    private static final By BRAND = By.xpath("//b[contains(text(),'Brand')]");
    private static final By QUANTITY_INPUT = By.id("quantity");
    private static final By ADD_TO_CART_BUTTON = By.xpath("//button[contains(text(),'Add to cart')]");
    private static final By VIEW_CART_LINK = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean areProductDetailsVisible() {
        return isDisplayed(PRODUCT_NAME)
                && isDisplayed(PRODUCT_CATEGORY)
                && isDisplayed(PRODUCT_PRICE)
                && isDisplayed(AVAILABILITY)
                && isDisplayed(CONDITION)
                && isDisplayed(BRAND);
    }

    public CartPage addProductToCart() {
        click(ADD_TO_CART_BUTTON);
        click(VIEW_CART_LINK);
        WaitUtils.waitForUrlContains(driver, "/view_cart");
        return new CartPage(driver);
    }

    public CartPage addProductToCartWithQuantity(String quantity) {
        type(QUANTITY_INPUT, quantity);
        click(ADD_TO_CART_BUTTON);
        click(VIEW_CART_LINK);
        WaitUtils.waitForUrlContains(driver, "/view_cart");
        return new CartPage(driver);
    }
}
