package com.qa.tests;

import com.qa.pages.LoginPage;
import com.qa.pages.InventoryPage;
import com.qa.utils.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class InventoryTests {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = Driver.getDriver();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void sortPriceLowToHigh()




    @AfterEach



}
