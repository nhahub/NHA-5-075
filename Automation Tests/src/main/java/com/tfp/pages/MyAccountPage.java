package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class MyAccountPage extends BasePage {
    public static final String PATH = "/my";

    private static final By PORTAL_DOCS = By.cssSelector(".o_portal_docs, .o_portal_my_home");
    private static final By SECTION_LINKS = By.cssSelector(".o_portal_docs a, .o_portal_my_home a");

    public MyAccountPage(WebDriver driver) {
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

    public MyAccountPage openPage() {
        open(PATH);
        return this;
    }

    public boolean isLoaded() {
        return visible(PORTAL_DOCS).isDisplayed() && currentUrl().contains(PATH);
    }

    public int sectionCount() {
        return all(SECTION_LINKS).size();
    }

    public void openSection(String name) {
        click(By.xpath("//a[contains(normalize-space(.), '" + name + "')]"));
    }
}
