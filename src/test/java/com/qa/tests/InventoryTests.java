package com.qa.tests;

import com.qa.pages.CartPage;
import com.qa.pages.LoginPage;
import com.qa.pages.InventoryPage;
import com.qa.utils.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTests {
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

    @Test //task 3
    public void sortPriceLowToHigh(){
        inventoryPage.dropdownSort("Price (low to high)");
        List<Double> actualPrices = inventoryPage.getPrices();
        List<Double> sortedPrices = new ArrayList<>(actualPrices);//Сохранение копии списка цен перед сортировкой
        Collections.sort(sortedPrices);
        Assertions.assertEquals(sortedPrices, actualPrices, "Цены на сайте не верно отсортированы по возрастанию!");
    }

    @Test //task 3
    public void sortPriceHighToLow(){
        inventoryPage.dropdownSort("Price (high to low)");
        List<Double> actualPrices = inventoryPage.getPrices();
        List<Double> sortedPrices = new ArrayList<>(actualPrices);//Сохранение копии списка цен перед сортировкой
        Collections.sort(sortedPrices, Collections.reverseOrder());
        Assertions.assertEquals(sortedPrices, actualPrices, "Цены на сайте не верно отсортированы по убыванию!");
    }

    @Test //task 4
    public void addOneGoodToCart (){
        String productName = inventoryPage.getFirstProductName();
        inventoryPage.addToCartFirstProduct();
        Assertions.assertEquals("1", inventoryPage.getCartBadgeText(), "Количество товаров отображается неверно!");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assertions.assertEquals(productName, cartPage.getCartItemName(), "В корзине отображается не тот товар, который был добавлен!");
    }

    @Test //task 5
    public void removeFromCart() {
        inventoryPage.addToCartFirstProduct();
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.removeFirstItem();
        Assertions.assertTrue(cartPage.isCartEmpty(), "Корзина не пустая после удаления товара!");
    }

    @Test //task 6
    public void addToCartButtonChangesToRemove() {
        // Текст кнопки до клика
        String beforeText = inventoryPage.getFirstButtonText();
        Assertions.assertEquals("Add to cart", beforeText,
                "Текст кнопки до добавления в корзину не 'Add to cart'!");

        // Клика по кнопке
        inventoryPage.addToCartFirstProduct();

        // Текст кнопки после клика
        String afterText = inventoryPage.getFirstButtonText();
        Assertions.assertEquals("Remove", afterText,
                "Текст кнопки после добавления в корзину не 'Remove'!");
    }

}
