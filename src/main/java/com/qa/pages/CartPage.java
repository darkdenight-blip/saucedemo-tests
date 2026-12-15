package com.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {this.driver = driver;}

    private final By firstItemInCart  = By.cssSelector("[data-test='inventory-item-name']");
    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By removeButton = By.cssSelector(".cart_button");
    private final By checkoutButton = By.cssSelector("[data-test='checkout']");

    /**
     * Возвращает название первого товара в корзине.
     */
    public String getCartItemName() {
        return driver.findElement(firstItemInCart).getText();
    }

    /**
     * Нажимает кнопку Remove для первого товара в корзине.
     * Ждёт появления кнопки до 10 секунд.
     */
    public void removeFirstItem() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> buttons = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(removeButton)
        );
        buttons.get(0).click();
    }

    /**
     * Проверяет, что корзина пуста (нет ни одного товара).
     */
    public boolean isCartEmpty() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.isEmpty();
    }

    /**
     * Нажимает кнопку Checkout для перехода к оформлению заказа.
     */
    public void clickCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton)
        );
        button.click();
    }

}