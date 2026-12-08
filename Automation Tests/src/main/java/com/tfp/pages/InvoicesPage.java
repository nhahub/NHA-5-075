package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class InvoicesPage extends BasePage {
    private static final By ROWS = By.cssSelector("table tbody tr");
    private static final By NUMBER_CELLS = By.cssSelector("table tbody tr td:first-child a, table tbody tr th a");

    public InvoicesPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public int addressCount() {
        return 0;
    }

    @Override
    public boolean fill(String name, String testUser) {
        return false;
    }

    @Override
    public List<String> rowTexts() {
        return List.of();
    }

    @Override
    public void openFirstInvoice() {

    }

    public void waitUntilLoaded() {
        waitForUrlContains("/my/invoices");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("table, .alert")));
    }

    public int invoiceCount() {
        return all(ROWS).size();
    }

    public List<WebElement> invoiceNumberLinks() {
        return all(NUMBER_CELLS);
    }
}
