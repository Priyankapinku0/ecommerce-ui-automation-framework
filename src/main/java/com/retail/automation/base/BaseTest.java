package com.retail.automation.base;

import com.retail.automation.utils.ConfigReader;
import com.retail.automation.utils.DriverFactory;
import com.retail.automation.utils.LocalAppServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    void setUp() {
        LocalAppServer.start();
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }
}
