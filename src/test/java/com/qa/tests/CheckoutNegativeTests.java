package com.qa.tests;

import com.qa.pages.CartPage;
import com.qa.pages.CheckoutPage;
import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import com.qa.utils.Driver;
import net.datafaker.Faker;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class CheckoutNegativeTests {
    private WebDriver driver;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        driver = Driver.getDriver();
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);

        String productName = inventoryPage.getFirstProductName();
        inventoryPage.addToCartFirstProduct();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

    }

    @AfterEach
    public void tearDown() {
        Driver.closeDriver();
    }

    @Test //Task 8 (first name)
    public void checkoutNoFirstName() {
        Faker faker = new Faker();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillUserInfo(
                "",
                faker.name().lastName(),
                faker.address().zipCode()
        );
        checkoutPage.clickContinue();

        Assertions.assertEquals(
                "Error: First Name is required",
                checkoutPage.getErrorMessage(),
                "Ошибка валидации First Name не отображается!"
        );

    }

    @Test //Task 8 (last name)
    public void checkoutNoLastName() {
        Faker faker = new Faker();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillUserInfo(
                faker.name().firstName(),
                "",
                faker.address().zipCode()
        );
        checkoutPage.clickContinue();

        Assertions.assertEquals(
                "Error: Last Name is required",
                checkoutPage.getErrorMessage(),
                "Ошибка валидации Second Name не отображается!"
        );

    }

    @Test //Task 8 (zip code)
    public void checkoutNoZip() {
        Faker faker = new Faker();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillUserInfo(
                faker.name().firstName(),
                faker.name().lastName(),
                ""
        );
        checkoutPage.clickContinue();

        Assertions.assertEquals(
                "Error: Postal Code is required",
                checkoutPage.getErrorMessage(),
                "Ошибка валидации ZIP (postal) code не отображается!"
        );

    }
}
