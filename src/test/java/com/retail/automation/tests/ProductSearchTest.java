package com.retail.automation.tests;

import com.retail.automation.base.BaseTest;
import com.retail.automation.pages.HomePage;
import com.retail.automation.pages.ProductsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ProductSearchTest extends BaseTest {

    @Test
    void shouldSearchProductSuccessfully() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickProducts();

        Assertions.assertTrue(productsPage.isProductsPageVisible(), "Products page should be visible");

        productsPage.searchProduct("Blue Top");
        Assertions.assertTrue(productsPage.isSearchResultVisible(), "Search results should be visible");
    }
}
