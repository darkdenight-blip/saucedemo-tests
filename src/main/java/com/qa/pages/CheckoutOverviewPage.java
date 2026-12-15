package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage {
    private final WebDriver driver;

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By subtotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.cssSelector("[data-test='finish']");

    /**
     * Возвращает сумму товаров (Item total) как число.
     * Текст на странице вида "Item total: $29.99" — парсим из него число.
     */
    public double getItemTotal() {
        return parseAmount(driver.findElement(subtotalLabel).getText());
    }

    /**
     * Нажимает кнопку Finish.
     */
    public void clickFinish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    /**
     * Вспомогательный: из строки "Item total: $29.99" делает 29.99.
     */
    private double parseAmount(String text) {
        // split по ":" → ["Item total", " $29.99"], берём хвост, чистим $ и пробелы
        String number = text.split(":")[1].replace("$", "").trim();
        return Double.parseDouble(number);
    }

    public double getTax() {
        return parseAmount(driver.findElement(taxLabel).getText());
    }

    public double getTotal() {
        return parseAmount(driver.findElement(totalLabel).getText());
    }

}
