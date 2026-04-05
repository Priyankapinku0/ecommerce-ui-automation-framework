package com.retail.automation.pages;

import com.retail.automation.base.BasePage;
import com.retail.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private static final By CART_BREADCRUMB = By.cssSelector("ul.breadcrumb");
    private static final By CART_ROWS = By.cssSelector("tbody tr");
    private static final By DELETE_FIRST_ITEM = By.cssSelector("a.cart_quantity_delete");
    private static final By EMPTY_CART_TEXT = By.id("empty_cart");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageVisible() {
        return isDisplayed(CART_BREADCRUMB);
    }

    public boolean isAnyProductPresentInCart() {
        return !driver.findElements(CART_ROWS).isEmpty();
    }

    public CartPage removeFirstProduct() {
        click(DELETE_FIRST_ITEM);
        return this;
    }

    public boolean isCartEmpty() {
        return WaitUtils.waitForVisibility(driver, EMPTY_CART_TEXT).isDisplayed();
    }
}
