package com.tfp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class BackendPage extends BasePage {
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

    private static final By WEB_CLIENT = By.cssSelector(".o_web_client");
    private static final By HOME_MENU = By.cssSelector(".o_home_menu");
    private static final By MENU_BRAND = By.cssSelector(".o_main_navbar .o_menu_brand");
    private static final By ACTION_AREA = By.cssSelector(".o_action_manager, .o_action");
    private static final By SEARCH_INPUT = By.cssSelector(".o_searchview_input");
    private static final By SEARCH_FACET = By.cssSelector(".o_searchview_facet");
    private static final By FORM_VIEW = By.cssSelector(".o_form_view");
    private static final By KANBAN_CARDS = By.cssSelector(".o_kanban_record:not(.o_kanban_ghost)");

    public BackendPage(WebDriver driver) {
        super(driver);
    }

    public void waitUntilReady() {
        wait.until(ExpectedConditions.presenceOfElementLocated(WEB_CLIENT));
    }

    public void restoreWebClient() {
        if (all(WEB_CLIENT).isEmpty()) {
            openWebClient();
        }
    }

    private void openWebClient() {
        open("/odoo");
        if (showsErrorPage()) open("/web");
        waitUntilReady();
    }

    public BackendPage openHome() {
        openWebClient();
        if (all(HOME_MENU).isEmpty()) {
            List<WebElement> toggles = all(By.cssSelector(".o_menu_toggle, .o_navbar_apps_menu button"));
            if (!toggles.isEmpty()) toggles.get(0).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(HOME_MENU));
        return this;
    }

    public BackendPage openApp(String appName) {
        openHome();
        String tile = "contains(concat(' ', normalize-space(@class), ' '), ' o_app ')";
        By exact = By.xpath("//*[" + tile + " and normalize-space(.)='" + appName + "']");
        By partial = By.xpath("//*[" + tile + " and contains(normalize-space(.), '" + appName + "')]");
        if (!all(exact).isEmpty()) click(exact);
        else if (!all(partial).isEmpty()) click(partial);
        else {
            StringBuilder names = new StringBuilder();
            for (WebElement t : all(By.cssSelector(".o_app"))) {
                names.append(t.getText().replace("\n", " ").trim()).append(", ");
            }
            throw new AssertionError("App '" + appName + "' is not on the home menu. Available: " + names);
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(ACTION_AREA));
        try {
            wait.until(d -> {
                List<WebElement> brand = d.findElements(MENU_BRAND);
                return brand.isEmpty() || brandMatches(brand.get(0).getText(), appName);
            });
        } catch (TimeoutException e) {
            List<WebElement> brand = all(MENU_BRAND);
            throw new AssertionError("Opened '" + (brand.isEmpty() ? "?" : brand.get(0).getText())
                    + "' instead of '" + appName + "'");
        }
        return this;
    }

    private static boolean brandMatches(String brand, String appName) {
        String b = brand.toLowerCase();
        if (b.contains(appName.toLowerCase())) return true;
        if (appName.equalsIgnoreCase("Kitchen Display")) {
            return b.contains("point of sale") || b.contains("preparation");
        }
        return false;
    }

    public void clickText(String text) {
        By exact = By.xpath("//*[(self::button or self::a or self::span or self::div[@role='button'])"
                + " and normalize-space(.)='" + text + "']");
        By partial = By.xpath("//*[(self::button or self::a) and contains(normalize-space(.), '" + text + "')]");
        if (!all(exact).isEmpty()) click(exact);
        else click(partial);
    }

    public void clickInCard(String card, String button) {
        By by = By.xpath("(//*[contains(@class,'o_kanban_record') or contains(@class,'o_card')]"
                + "[contains(normalize-space(.), '" + card + "')]"
                + "//*[(self::button or self::a) and contains(normalize-space(.), '" + button + "')])[1]");
        click(by);
    }

    public boolean bodyContains(String text) {
        return bodyText().toLowerCase().contains(text.toLowerCase());
    }

    public boolean isFormOpen() {
        try {
            return visible(FORM_VIEW).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int kanbanCardCount() {
        return all(KANBAN_CARDS).size();
    }

    public void search(String text) {
        type(SEARCH_INPUT, text);
        visible(SEARCH_INPUT).sendKeys(Keys.ENTER);
    }

    public boolean hasSearchFacet() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_FACET));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollActionAreaToBottom() {
        js("var e=document.querySelector('.o_content')||document.scrollingElement;e.scrollTop=e.scrollHeight;");
    }

    public long actionAreaScrollTop() {
        Object v = js("var e=document.querySelector('.o_content')||document.scrollingElement;return Math.round(e.scrollTop);");
        return ((Number) v).longValue();
    }

    public void refresh() {
        driver.navigate().refresh();
        waitUntilReady();
    }

    public void switchView(String viewName) {
        click(By.cssSelector("button.o_switch_view.o_" + viewName.toLowerCase()));
    }

    public boolean isViewActive(String viewName) {
        return !all(By.cssSelector("button.o_switch_view.o_" + viewName.toLowerCase() + ".active")).isEmpty();
    }

    public void applyFirstFilter() {
        click(By.cssSelector(".o_searchview_dropdown_toggler"));
        click(By.cssSelector(".o_filter_menu .o-dropdown-item, .o_filter_menu .dropdown-item"));
    }

    public void clearSearchFacets() {
        for (int i = 0; i < 5 && !all(SEARCH_FACET).isEmpty(); i++) {
            click(By.cssSelector(".o_searchview_facet .o_facet_remove"));
        }
    }

    public boolean noSearchFacet() {
        return all(SEARCH_FACET).isEmpty();
    }

    public boolean showsEmptyState() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".o_view_nocontent, .o_nocontent_help")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickPrevious() {
        click(By.cssSelector(".o_gantt_button_prev, .o_calendar_button_prev, .o_grid_navigation_buttons button[data-hotkey='p'],"
                + " button[title='Previous'], button[aria-label='Previous']"));
    }

    public void clickNext() {
        click(By.cssSelector(".o_gantt_button_next, .o_calendar_button_next, .o_grid_navigation_buttons button[data-hotkey='n'],"
                + " button[title='Next'], button[aria-label='Next']"));
    }

    public String contentText() {
        return visible(By.cssSelector(".o_action_manager, .o_action")).getText();
    }
}
