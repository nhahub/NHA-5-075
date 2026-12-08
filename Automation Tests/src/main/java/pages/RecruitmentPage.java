package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.ArrayList;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class RecruitmentPage {

    public WebDriver driver;
    public WebDriverWait wait;
    private String baseUrl = "https://demo.odoo.com";
    private String appUrl;

    public RecruitmentPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void openSite() {
        driver.get(baseUrl);
        wait.until(ExpectedConditions.urlContains("/odoo"));
        pause(5000);
        fixTabs();
        System.out.println("site opened: " + driver.getCurrentUrl());
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".o_main_navbar, .o_navbar, .o_action_manager")));

        appUrl = driver.getCurrentUrl().split("/odoo")[0] + "/odoo";
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openStartPage() {
        fixTabs();
        closeModals();

        new Actions(driver).sendKeys(Keys.ESCAPE).perform();

        driver.get(appUrl);
        waitFor(".o_main_navbar, .o_navbar");
    }

    public void fixTabs() {
        Set<String> tabs = driver.getWindowHandles();
        if (tabs.size() > 1) {
            List<String> list = new ArrayList<>(tabs);
            String last = list.get(list.size() - 1);
            for (String tab : list) {
                if (!tab.equals(last)) {
                    driver.switchTo().window(tab);
                    driver.close();
                }
            }
            driver.switchTo().window(last);
        }
    }
    public void closeChromeInternalTabs() {
        pause(3000);
        try {
            List<String> handles = new ArrayList<>(driver.getWindowHandles());
            String keep = null;
            for (String h : handles) {
                driver.switchTo().window(h);
                if (driver.getCurrentUrl().startsWith("chrome://") && handles.size() > 1) {
                    driver.close();
                } else {
                    keep = h;
                }
            }
            if (keep != null) driver.switchTo().window(keep);
        } catch (Exception ignored) { }
    }
    public WebElement waitFor(String css) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(css)));
    }

    public WebElement findShown(String text) {
        String exact = "//*[self::a or self::button or self::span or self::div][normalize-space()='" + text + "']";
        String part = "//*[self::a or self::button][contains(normalize-space(),'" + text + "')]";
        for (String xp : new String[]{exact, part}) {
            for (WebElement e : driver.findElements(By.xpath(xp))) {
                try {
                    if (e.isDisplayed() && e.isEnabled()) {
                        return e;
                    }
                } catch (StaleElementReferenceException ex) {

                }
            }
        }
        return null;
    }

    public void clickText(String text) {
        WebElement e = wait.until(d -> findShown(text));
        try {
            e.click();
        } catch (WebDriverException ex) {
            jsClick(e);
        }
    }

    public boolean modalShown() {
        for (WebElement m : driver.findElements(By.cssSelector(".modal"))) {
            try {
                if (m.isDisplayed()) {
                    return true;
                }
            } catch (StaleElementReferenceException e) {

            }
        }
        return false;
    }

    public void closeModals() {
        for (int i = 0; i < 3; i++) {
            if (!modalShown()) {
                return;
            }
            try {
                jsClick(driver.findElement(By.cssSelector(".modal .btn-close, .modal-header button.close")));
            } catch (Exception e) {
                new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            }
            pause(700);
        }
    }

    public void modalPrimary() {
        By by = By.cssSelector(".modal-footer .btn-primary");
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
        pause(1500);
    }

    public void refuseApp() {
        clickText("Refuse");
        waitFor(".modal");
        modalPrimary();
    }

    public void jsClick(WebElement e) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click()", e);
    }

    public void clickNew() {
        String[] css = {".o-kanban-button-new", ".o_list_button_add", ".o_form_button_create", ".o_control_panel button.btn-primary"};
        wait.until(d -> {
            for (String c : css) {
                for (WebElement e : d.findElements(By.cssSelector(c))) {
                    if (e.isDisplayed() && e.isEnabled()) {
                        return e;
                    }
                }
            }
            return null;
        }).click();
        pause(1000);
    }

    public void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void openApp(String name) {
        By appIcon = By.xpath("//a[contains(@class,'o_app') and contains(.,'" + name + "')]");
        By toggleBy = By.cssSelector(".o_menu_toggle, .o_navbar_apps_menu button");
        if (driver.findElements(appIcon).isEmpty()) {

            wait.until(ExpectedConditions.elementToBeClickable(toggleBy)).click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(appIcon)).click();
        waitFor(".o_action");
        pause(2000);
    }

    public void openMenu(String menu, String item) {
        if (findShown(item) == null) {
            clickText(menu);
        }
        clickText(item);
        waitFor(".o_action");
        pause(2000);
    }

    public void openRecruitment() {
        openApp("Recruitment");
    }

    public void type(String css, String value) {
        WebElement el = waitFor(css);
        el.click();
        el.clear();
        el.sendKeys(value);
    }

    public boolean noError() {
        return driver.findElements(By.cssSelector(".o_error_dialog, .modal-dialog .o_dialog_error")).isEmpty();
    }

    public void save() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".o_form_button_save, .o_list_button_save"))).click();
    }

    public void saveIfShown() {
        for (WebElement b : driver.findElements(By.cssSelector(".o_form_button_save"))) {
            if (b.isDisplayed()) {
                b.click();
                pause(1000);
                return;
            }
        }
    }

    public void createJob(String name) {
        openRecruitment();
        clickNew();
        type(".o_field_widget[name='name'] input, .o_field_widget[name='name'] textarea, .modal input", name);
        save();
        pause(2000);
    }

    public void openJob(String name) {
        openRecruitment();
        waitFor(".o_kanban_record");
        List<WebElement> found = driver.findElements(
                By.xpath("//*[contains(@class,'o_kanban_record')]//*[contains(text(),'" + name + "')]"));
        if (found.size() > 0) {
            found.get(0).click();
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".o_kanban_record .o_primary, .o_kanban_record"))).click();
        }
        pause(2000);
    }

    public void openFirstApp(String jobName) {
        openJob(jobName);
        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".o_kanban_group .o_kanban_record")));
        try {
            card.click();
        } catch (WebDriverException e) {

            jsClick(card);
        }
        waitFor(".o_form_view");
    }
}
