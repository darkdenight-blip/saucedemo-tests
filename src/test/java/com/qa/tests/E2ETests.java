package com.qa.tests;

import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import com.qa.utils.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class E2ETests {
    private WebDriver driver;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        driver = Driver.getDriver();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
    }

    @AfterEach
    public void tearDown() {
        Driver.closeDriver();
    }

    @Test //task 7
    public void fullCheckoutFlow() {

    

    }
}
