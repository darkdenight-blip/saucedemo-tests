package com.qa.tests;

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
    public void sortPriceLowToHigh(){
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.dropdownSort("Price (low to high)");
        List<Double> actualPrices = inventoryPage.getPrices();
        List<Double> sortedPrices = new ArrayList<>(actualPrices);//Сохранение копии списка цен перед сортировкой
        Collections.sort(sortedPrices);
        Assertions.assertEquals(sortedPrices, actualPrices, "Цены на сайте не верно отсортированы по возрастанию!");
    }

    @Test
    public void sortPriceHighToLow(){
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.dropdownSort("Price (high to low)");
        List<Double> actualPrices = inventoryPage.getPrices();
        List<Double> sortedPrices = new ArrayList<>(actualPrices);//Сохранение копии списка цен перед сортировкой
        Collections.sort(sortedPrices, Collections.reverseOrder());
        Assertions.assertEquals(sortedPrices, actualPrices, "Цены на сайте не верно отсортированы по убыванию!");
    }

    @AfterEach
    public void tearDown() {
        // Закрываем браузер и убиваем процесс после каждого теста
        Driver.closeDriver();
    }


}
