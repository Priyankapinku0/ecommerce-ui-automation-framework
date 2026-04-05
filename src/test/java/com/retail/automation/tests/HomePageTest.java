package com.retail.automation.tests;

import com.retail.automation.base.BaseTest;
import com.retail.automation.pages.HomePage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class HomePageTest extends BaseTest {

    @Test
    void shouldLoadHomePageSuccessfully() {
        HomePage homePage = new HomePage(driver);
        Assertions.assertTrue(homePage.isHomePageVisible(), "Home page should be visible successfully");
    }
}
