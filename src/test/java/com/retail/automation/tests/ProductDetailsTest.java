package com.retail.automation.tests;

import com.retail.automation.base.BaseTest;
import com.retail.automation.pages.HomePage;
import com.retail.automation.pages.ProductDetailsPage;
import com.retail.automation.pages.ProductsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ProductDetailsTest extends BaseTest {

    @Test
    void shouldOpenProductDetailsSuccessfully() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProducts();
        ProductDetailsPage productDetailsPage = productsPage.openFirstProductDetails();

        Assertions.assertTrue(productDetailsPage.areProductDetailsVisible(),
                "Product details should be visible");
    }
}
