package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By firstNameField = By.cssSelector("[data-test='firstName']");
    private final By lastNameField = By.cssSelector("[data-test='lastName']");
    private final By zipField = By.cssSelector("[data-test='postalCode']");
    private final By continueButton = By.cssSelector("[data-test='continue']");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    /**
     * Заполняет форму информации о покупателе.
     *
     * @param firstName имя
     * @param lastName  фамилия
     * @param zip       почтовый индекс
     */
    public void fillUserInfo(String firstName, String lastName, String zip) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipField)).sendKeys(zip);
    }

    /**
     * Нажимает кнопку Continue для перехода к обзору заказа.
     */
    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(continueButton)
        );
        button.click();
    }

    /**
     * «Boзвращает тeкcт οшибки валидации на фοрмe сheckout.︃ Ждёт пoявления ошибки дo 10 секунд.»
     */
    public String getErrorMessage (){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement error = wait.until(
                ExpectedConditions.presenceOfElementLocated(errorMessage)
        );
        return error.getText();
    }

}
