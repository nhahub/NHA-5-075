package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class AddressesPage extends BasePage {
    private static final By ADD_ADDRESS = By.xpath("//a[contains(normalize-space(.), 'Add address')]");
    private static final By FORM_NAME = By.cssSelector("form input[name='name']");
    private static final By SAVE = By.xpath(
            "//form//*[(self::a or self::button) and (contains(normalize-space(.), 'Save')"
                    + " or contains(normalize-space(.), 'Next') or contains(normalize-space(.), 'Confirm'))]");

    public AddressesPage(WebDriver driver) {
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

    public AddressesPage openPage() {
        open("/my/addresses");
        return this;
    }

    public void clickAddAddress() {
        click(ADD_ADDRESS);
        visible(FORM_NAME);
    }

    public void submitForm() {
        click(SAVE);
    }

    public boolean isFormStillDisplayed() {
        return !all(FORM_NAME).isEmpty() && all(FORM_NAME).get(0).isDisplayed();
    }

    public long invalidFieldCount() {
        Object n = js("return document.querySelectorAll("
                + "'form :invalid, form .is-invalid, form .o_has_error').length;");
        return (Long) n;
    }

    public boolean Open() {
        return false;
    }
}
