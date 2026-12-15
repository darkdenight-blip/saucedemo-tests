package com.qa.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    public InventoryPage(WebDriver driver) {this.driver = driver;}

    private final By sortDropdown = By.cssSelector(".product_sort_container");
    private final By priceElements = By.cssSelector(".inventory_item_price");

    private final By buttonAddToCart    = By.cssSelector(".btn_inventory");
    private final By shoppingCartStatus = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By shoppingCartLink   = By.cssSelector("[data-test='shopping-cart-link']");

    private final By firstItemName = By.cssSelector("[data-test='inventory-item-name']");

    /**
     * Добавляет первый доступный товар в корзину.
     * Находит все кнопки "Add to cart" на странице,
     * берет первую из списка и кликает по ней.
     */
    public void addToCartFirstProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(buttonAddToCart)
        );
        buttons.get(0).click();
    }

    /**
     * Возвращает название первого товара на странице товаров
     */
    public String getFirstProductName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement name = wait.until(
                ExpectedConditions.presenceOfElementLocated(firstItemName)
        );
        return name.getText();
    }

    /**
     * Возвращает текст первой кнопки на странице инвентаря.
     * До клика это "Add to cart", после клика — "Remove".
     */
    public String getFirstButtonText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(buttonAddToCart)
        );
        return buttons.get(0).getText();
    }

    /**
     * Возвращает текст бейджика корзины.
     * Используется для проверки количества добавленных товаров.
     */
    public String getCartBadgeText() {
        return driver.findElement(shoppingCartStatus).getText();
    }

    /**
     * Нажимает на кнопку корзины.
     * Используется для проверки перехода к странице корзины.
     */
    public void goToCart() {
        driver.findElement(shoppingCartLink).click();
    }

    /**
     * Выбирает вариант сортировки товаров из выпадающего списка по его отображаемому тексту.
     *
     * @param sortOption текст варианта сортировки (например, "Price (low to high)")
     */
    public void dropdownSort (String sortOption) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement dropdown = wait.until(
                ExpectedConditions.presenceOfElementLocated(sortDropdown)
        );
        Select select = new Select (driver.findElement(sortDropdown));
        select.selectByVisibleText(sortOption);
    }

    /**
     * Собирает цены всех товаров со страницы, очищает их от знака '$'
     * и преобразует в числовой формат.
     *
     * @return список актуальных цен товаров в порядке их отображения на странице
     */
    public List<Double> getPrices (){
        List<WebElement> elements = driver.findElements(priceElements);
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            String priceText = element.getText().replace("$", "");
            double price = Double.parseDouble(priceText);
            prices.add(price);
        }
        return prices;
    }


}
