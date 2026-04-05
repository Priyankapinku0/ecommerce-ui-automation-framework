package com.retail.automation.tests;

import com.retail.automation.base.BaseTest;
import com.retail.automation.pages.CartPage;
import com.retail.automation.pages.HomePage;
import com.retail.automation.pages.ProductsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RemoveFromCartTest extends BaseTest {

    @Test
    void shouldRemoveProductFromCartSuccessfully() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProducts();
        CartPage cartPage = productsPage.addFirstProductToCartAndViewCart();

        Assertions.assertTrue(cartPage.isAnyProductPresentInCart(), "Product should exist before deletion");

        cartPage.removeFirstProduct();
        Assertions.assertTrue(cartPage.isCartEmpty(), "Cart should be empty after product removal");
    }
}
