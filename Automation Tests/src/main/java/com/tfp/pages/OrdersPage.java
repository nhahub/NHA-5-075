package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public abstract class OrdersPage extends BasePage {
    private static final By ROWS = By.cssSelector("table tbody tr");
    private static final By NUMBER_LINKS = By.cssSelector("table tbody tr td:first-child a, table tbody tr th a");

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpen() {
        waitForUrlContains("/my/orders");
        return currentUrl().contains("/my/orders");
    }

    public void waitUntilLoaded() {
        waitForUrlContains("/my/orders");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("table, .alert")));
    }

    public List<String> rowTexts() {
        return all(ROWS).stream().map(e -> e.getText().trim()).toList();
    }

    public List<WebElement> numberLinks() {
        return all(NUMBER_LINKS);
    }

    public void openFirstOrder() {
        click(NUMBER_LINKS);
    }

    public String contentText() {
        return visible(By.cssSelector("main, #wrap")).getText();
    }
}
