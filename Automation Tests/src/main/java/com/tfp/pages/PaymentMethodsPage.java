package com.tfp.pages;

import org.openqa.selenium.WebDriver;

public abstract class PaymentMethodsPage extends BasePage {
    public PaymentMethodsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpen() {
        waitForUrlContains("payment_method");
        return currentUrl().contains("payment_method");
    }
}
