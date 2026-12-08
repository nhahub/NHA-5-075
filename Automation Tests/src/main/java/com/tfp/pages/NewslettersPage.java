package com.tfp.pages;

import org.openqa.selenium.WebDriver;

import java.util.List;

public class NewslettersPage extends BasePage {
    public NewslettersPage(WebDriver driver) {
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

    public boolean isOpen() {
        wait.until(d -> !d.getCurrentUrl().endsWith("/my") && !d.getCurrentUrl().endsWith("/my/"));
        return bodyText().toLowerCase().contains("newsletter");
    }
}
