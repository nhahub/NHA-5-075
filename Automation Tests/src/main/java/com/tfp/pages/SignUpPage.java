package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SignUpPage extends BasePage {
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

    private static final By SUBMIT = By.cssSelector("form.oe_signup_form button[type='submit'], form button[type='submit']");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    public SignUpPage openPage() {
        open("/web/signup");
        visible(By.name("login"));
        return this;
    }

    public void openFromLoginPage() {
        open("/web/login");
        click(By.partialLinkText("have an account"));
    }

    public boolean isFormDisplayed() {
        return !all(By.name("login")).isEmpty() && all(By.name("login")).get(0).isDisplayed();
    }

    public boolean isOnSignupPage() {
        return currentUrl().contains("/web/signup");
    }

    public void fillAndSubmit(String email, String name, String password, String confirm) {
        if (email != null) type(By.name("login"), email);
        if (name != null) type(By.name("name"), name);
        if (password != null) type(By.name("password"), password);
        if (confirm != null) type(By.name("confirm_password"), confirm);
        click(SUBMIT);
    }

    public boolean showsError() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6)).until(d -> (Long) js(
                    "return document.querySelectorAll('.alert-danger, .is-invalid, .o_has_error, form :invalid').length;") > 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
