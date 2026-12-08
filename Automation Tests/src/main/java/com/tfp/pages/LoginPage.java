package com.tfp.pages;

import com.tfp.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class LoginPage extends BasePage {
    private static final By LOGIN = By.id("login");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.cssSelector("form.oe_login_form button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public MyAccountPage loginAs(String user, String password) {
        open("/web/login" + Config.dbQuery());
        type(LOGIN, user);
        type(PASSWORD, password);
        click(SUBMIT);
        return new MyAccountPage(driver);
    }
}
