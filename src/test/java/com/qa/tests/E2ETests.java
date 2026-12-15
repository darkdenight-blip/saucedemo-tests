package com.qa.tests;

import com.qa.pages.*;
import com.qa.utils.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import net.datafaker.Faker;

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
        Faker faker = new Faker();
        String productName = inventoryPage.getFirstProductName();
        inventoryPage.addToCartFirstProduct();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillUserInfo(
                faker.name().firstName(),
                faker.name().lastName(),
                faker.address().zipCode()
        );
        checkoutPage.clickContinue();

        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);

        double subtotal = overviewPage.getItemTotal();
        double tax = overviewPage.getTax();
        double total = overviewPage.getTotal();

        Assertions.assertEquals(subtotal * 0.08, tax, 0.01, "Налог не равен 8% от суммы!");
        Assertions.assertEquals(subtotal + tax, total, 0.01, "Итоговая сумма не совпадает!");

        overviewPage.clickFinish();

        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assertions.assertEquals(
                "Thank you for your order!",
                completePage.getCompleteHeaderText(),
                "Финальная страница не отображается!"
        );

    }
}
