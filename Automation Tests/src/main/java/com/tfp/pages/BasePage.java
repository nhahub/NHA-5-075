package com.tfp.pages;

import com.tfp.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open(String path) {
        driver.get(Config.baseUrl() + path);
    }

    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected void click(By by) {
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    protected void type(By by, String text) {
        WebElement el = visible(by);
        el.clear();
        el.sendKeys(text);
    }

    protected List<WebElement> all(By by) {
        return driver.findElements(by);
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    public void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    public String bodyText() {
        return visible(By.tagName("body")).getText();
    }

    public boolean showsErrorPage() {
        String text = bodyText().toLowerCase();
        String title = String.valueOf(driver.getTitle()).toLowerCase();
        return text.contains("internal server error")
                || text.contains("page not found")
                || text.contains("traceback")
                || title.contains("error")
                || title.contains("404");
    }

    protected Object js(String script) {
        return ((JavascriptExecutor) driver).executeScript(script);
    }

    public boolean waitForUrlChange(String before) {
        try {
            wait.until(d -> !d.getCurrentUrl().equals(before));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public abstract int addressCount();

    public abstract boolean fill(String name, String testUser);

    public abstract List<String> rowTexts();

    public abstract void openFirstInvoice();
}
