package com.retail.automation.pages;

import com.retail.automation.base.BasePage;
import com.retail.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private static final By ALL_PRODUCTS_TITLE = By.xpath("//h2[contains(text(),'All Products')]");
    private static final By PRODUCTS_LIST = By.cssSelector("div.features_items");
    private static final By FIRST_VIEW_PRODUCT = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");
    private static final By SEARCHED_PRODUCTS_TITLE = By.xpath("//h2[contains(text(),'Searched Products')]");
    private static final By SEARCH_RESULTS = By.cssSelector("div.features_items div.product-image-wrapper");
    private static final By FIRST_ADD_TO_CART = By.xpath("(//a[contains(@class,'add-to-cart') and contains(text(),'Add to cart')])[1]");
    private static final By CONTINUE_SHOPPING_BUTTON = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private static final By VIEW_CART_LINK = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageVisible() {
        return isDisplayed(ALL_PRODUCTS_TITLE) && isDisplayed(PRODUCTS_LIST);
    }

    public ProductDetailsPage openFirstProductDetails() {
        scrollIntoView(FIRST_VIEW_PRODUCT);
        click(FIRST_VIEW_PRODUCT);
        WaitUtils.waitForUrlContains(driver, "/product_details/");
        return new ProductDetailsPage(driver);
    }

    public ProductsPage searchProduct(String productName) {
        type(SEARCH_INPUT, productName);
        click(SEARCH_BUTTON);
        WaitUtils.waitForVisibility(driver, SEARCHED_PRODUCTS_TITLE);
        return this;
    }

    public boolean isSearchResultVisible() {
        return isDisplayed(SEARCHED_PRODUCTS_TITLE) && isDisplayed(SEARCH_RESULTS);
    }

    public ProductsPage addFirstProductToCartAndContinue() {
        scrollIntoView(FIRST_ADD_TO_CART);
        jsClick(FIRST_ADD_TO_CART);
        click(CONTINUE_SHOPPING_BUTTON);
        return this;
    }

    public CartPage addFirstProductToCartAndViewCart() {
        scrollIntoView(FIRST_ADD_TO_CART);
        jsClick(FIRST_ADD_TO_CART);
        click(VIEW_CART_LINK);
        WaitUtils.waitForUrlContains(driver, "/view_cart");
        return new CartPage(driver);
    }
}
