package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SecurityPage extends BasePage {
    private static final By OLD = By.cssSelector("input[name='old']");
    private static final By NEW1 = By.cssSelector("input[name='new1']");
    private static final By NEW2 = By.cssSelector("input[name='new2']");
    private static final By SUBMIT = By.xpath("//form[.//input[@name='old']]//button[@type='submit']");

    public SecurityPage(WebDriver driver) {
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

    public SecurityPage openPage() {
        open("/my/security");
        if (!all(By.xpath("//button[contains(normalize-space(.), 'Change Password')]")).isEmpty()
                && all(OLD).isEmpty()) {
            click(By.xpath("//button[contains(normalize-space(.), 'Change Password')]"));
        }
        visible(OLD);
        return this;
    }

    public void submitPasswordChange(String current, String newPassword, String verify) {
        if (!current.isEmpty()) type(OLD, current);
        if (!newPassword.isEmpty()) type(NEW1, newPassword);
        if (!verify.isEmpty()) type(NEW2, verify);
        click(SUBMIT);
    }

    public boolean showsValidationError() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6)).until(d -> (Long) js(
                    "return document.querySelectorAll('.alert-danger, .is-invalid, .o_has_error, form :invalid').length;") > 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
