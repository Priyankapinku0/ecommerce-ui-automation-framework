package com.retail.automation.tests;

import com.retail.automation.base.BaseTest;
import com.retail.automation.pages.CartPage;
import com.retail.automation.pages.HomePage;
import com.retail.automation.pages.ProductsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AddToCartTest extends BaseTest {

    @Test
    void shouldAddProductToCartSuccessfully() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProducts();
        CartPage cartPage = productsPage.addFirstProductToCartAndViewCart();

        Assertions.assertTrue(cartPage.isCartPageVisible(), "Cart page should be visible");
        Assertions.assertTrue(cartPage.isAnyProductPresentInCart(), "At least one product should be present in cart");
    }
}
