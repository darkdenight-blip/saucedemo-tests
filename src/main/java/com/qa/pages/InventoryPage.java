package com.qa.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    public InventoryPage(WebDriver driver) {this.driver = driver;}

    private final By sortDropdown = By.cssSelector(".product_sort_container");
    private final By priceElements = By.cssSelector(".inventory_item_price");

    /**
     * Выбирает вариант сортировки товаров из выпадающего списка по его отображаемому тексту.
     *
     * @param sortOption текст варианта сортировки (например, "Price (low to high)")
     */
    public void dropdownSort (String sortOption) {
        //LoginPage loginPage = new LoginPage (driver);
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
