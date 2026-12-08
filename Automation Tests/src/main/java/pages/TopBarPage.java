package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class TopBarPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private WebDriverWait longWait;

    private final By topBar = By.cssSelector("nav.o_main_navbar");
    private final By companyButton = By.cssSelector("button.o_switch_company_menu");
    private final By companyName =
            By.cssSelector("button.o_switch_company_menu .oe_topbar_name");
    private final By userMenuButton = By.cssSelector("button.o_user_menu");
    private final By userStatusDot =
            By.cssSelector("button.o_user_menu .o-mail-ImStatus");

    private final By messagesButton =
            By.cssSelector("button.o-mail-DiscussSystray-class");
    private final By activitiesButton =
            By.xpath("//button[.//i[@aria-label='Activities']]");
    private final By aiButton = By.cssSelector("button[title='Ask AI']");

    private final By messagesPanel =
            By.cssSelector(".o-mail-MessagingMenuInDropdown");
    private final By activitiesPanel = By.cssSelector(".o-mail-ActivityMenu");
    private final By aiPanel = By.cssSelector(".o-mail-ChatWindow.o-isAiComposer");

    private final By userMenu = By.cssSelector(".o-dropdown--menu");
    private final By logoutItem =
            By.cssSelector(".o-dropdown--menu [data-menu='logout']");
    private final By statusItem =
            By.cssSelector(".o-dropdown--menu a.o-dropdown--has-parent");
    private final By shortcutsItem =
            By.cssSelector(".o-dropdown--menu [data-menu='shortcuts']");
    private final By preferencesItem =
            By.cssSelector(".o-dropdown--menu [data-menu='preferences']");

    private final By commandPalette = By.cssSelector(".o_command_palette");
    private final By commandSearch = By.cssSelector(".o_command_palette input");

    private final By preferencesForm =
            By.cssSelector(".o_hr_user_preferences_form_view");
    private final By dialogClose =
            By.cssSelector(".modal.o_technical_modal .btn-close");

    private final By statusSubMenu = By.cssSelector(".o-mail-ImStatusDropdown");
    private final By activeStatusItem =
            By.cssSelector(".o-mail-ImStatusDropdown .dropdown-item.active");
    private final By doNotDisturbNote =
            By.cssSelector(".o-mail-ImStatusDropdown .small.text-muted");

    private final By companyMenu =
            By.cssSelector(".o_switch_company_menu_dropdown");
    private final By companyItems =
            By.cssSelector(".o_switch_company_menu_dropdown .o_switch_company_item");
    private final By companySearch = By.cssSelector(
            ".o_switch_company_menu_dropdown input[type='text']");

    private final By loginForm = By.cssSelector("form.oe_login_form");

    public TopBarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(240));
    }

    public void waitForBackOffice(){
        longWait.pollingEvery(Duration.ofSeconds(5)).until(d ->
                d.getCurrentUrl().contains("/odoo")
                        && !d.getCurrentUrl().contains("saas_worker"));
        longWait.until(ExpectedConditions.visibilityOfElementLocated(topBar));
    }

    public Boolean isTopBarDisplayed() {
        return !driver.findElements(topBar).isEmpty()
                && driver.findElement(topBar).isDisplayed();
    }

    public String getCompanyNameInTopBar() {
        return driver.findElement(companyName).getText().trim();
    }

    public String getUserStatusTitle() {
        return driver.findElement(userStatusDot).getAttribute("title");
    }

    public void waitForUserStatusTitle(String expectedTitle) {
        wait.until(d ->
                expectedTitle.equals(d.findElement(userStatusDot).getAttribute("title")));
    }

    public Boolean isUserStatusRed() {
        return driver.findElement(userStatusDot).getAttribute("class")
                .contains("text-danger");
    }

    public void openMessagesPanel() {
        driver.findElement(messagesButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(messagesPanel));
    }

    public Boolean isMessagesPanelDisplayed() {
        return isElementDisplayed(messagesPanel);
    }

    public String getMessagesPanelText() {
        return driver.findElement(messagesPanel).getText().replace("\n", " ");
    }

    public void closeMessagesPanel() {
        driver.findElement(messagesButton).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(messagesPanel));
    }

    public void openActivitiesPanel() {
        driver.findElement(activitiesButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(activitiesPanel));
    }

    public Boolean isActivitiesPanelDisplayed() {
        return isElementDisplayed(activitiesPanel);
    }

    public String getActivitiesPanelText() {
        return driver.findElement(activitiesPanel).getText().replace("\n", " ");
    }

    public void closeActivitiesPanel() {
        driver.findElement(activitiesButton).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(activitiesPanel));
    }

    public void openAiPanel() {
        driver.findElement(aiButton).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(aiPanel));
    }

    public Boolean isAiPanelDisplayed() {
        return isElementDisplayed(aiPanel);
    }

    public String getAiPanelText() {
        return driver.findElement(aiPanel).getText().replace("\n", " ");
    }

    public void openUserMenu() {
        boolean menuClosed = driver.findElements(logoutItem).isEmpty()
                || !driver.findElement(logoutItem).isDisplayed();
        if (menuClosed) {
            driver.findElement(userMenuButton).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutItem));
    }

    public Boolean isLogoutDisplayed() {
        return !driver.findElements(logoutItem).isEmpty()
                && driver.findElement(logoutItem).isDisplayed();
    }

    public Boolean isUserMenuDisplayed() {
        return isElementDisplayed(userMenu);
    }

    public String getStatusInUserMenu() {
        return driver.findElement(statusItem).getText().trim();
    }

    public void clickLogout() {
        openUserMenu();
        driver.findElement(logoutItem).click();
    }

    public void openShortcuts() {
        openUserMenu();
        driver.findElement(shortcutsItem).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(commandPalette));
    }

    public Boolean isShortcutsWindowDisplayed() {
        return isElementDisplayed(commandPalette);
    }

    public String getShortcutsSearchPlaceholder() {
        return driver.findElement(commandSearch).getAttribute("placeholder");
    }

    public String getShortcutsText() {
        return driver.findElement(commandPalette).getText().replace("\n", " ");
    }

    public void openMyPreferences() {
        openUserMenu();
        driver.findElement(preferencesItem).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(preferencesForm));
    }

    public Boolean isPreferencesDialogDisplayed() {
        return isElementDisplayed(preferencesForm);
    }

    public String getPreferencesDialogTitle() {
        WebElement dialog = driver.findElement(preferencesForm)
                .findElement(By.xpath("./ancestor::div[contains(@class,'modal')][1]"));
        return dialog.findElement(By.cssSelector(".modal-title")).getText().trim();
    }

    public String getPreferencesDialogText(){
        WebElement dialog = driver.findElement(preferencesForm).findElement(
                By.xpath("./ancestor::div[contains(@class,'modal')][1]"));
        wait.until(d -> dialog.getText().contains("Update Preferences"));
        return dialog.getText().replace("\n", " ");
    }

    private By statusOption(String statusName) {
        return By.xpath("//*[contains(@class,'o-mail-ImStatusDropdown')]"
                + "//span[contains(@class,'dropdown-item')][contains(.,'"
                + statusName + "')]");
    }

    public void openStatusSubMenu() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(statusItem)).perform();
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusSubMenu));
    }

    public Boolean isStatusOptionDisplayed(String statusName) {
        return driver.findElement(statusOption(statusName)).isDisplayed();
    }

    public void changeStatus(String statusName) {
        openUserMenu();
        openStatusSubMenu();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                statusOption(statusName)));
        driver.findElement(statusOption(statusName)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(statusSubMenu));
    }

    public String getActiveStatus() {
        return driver.findElement(activeStatusItem).getText().trim().split("\n")[0];
    }

    public String getDoNotDisturbNote() {
        return driver.findElement(doNotDisturbNote).getText().trim();
    }

    public void openCompanyMenu() {
        boolean menuClosed = driver.findElements(companyMenu).isEmpty()
                || !driver.findElement(companyMenu).isDisplayed();
        if (menuClosed) {
            driver.findElement(companyButton).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyMenu));
    }

    public Boolean isCompanyMenuDisplayed() {
        return isElementDisplayed(companyMenu);
    }

    public List<WebElement> getVisibleCompanyItems() {
        return driver.findElements(companyItems);
    }

    public Boolean isCompanyListed(String name) {
        for (WebElement item : getVisibleCompanyItems()) {
            if (item.isDisplayed() && item.getText().contains(name)) {
                return true;
            }
        }
        return false;
    }

    public int getVisibleCompanyCount() {
        int count = 0;
        for (WebElement item : getVisibleCompanyItems()) {
            if (item.isDisplayed()) {
                count++;
            }
        }
        return count;
    }

    public void waitForVisibleCompanyCount(int expected) {
        wait.until(d -> getVisibleCompanyCount() == expected);
    }

    public void waitForCompanyList() {
        wait.until(d -> getVisibleCompanyCount() > 0);
    }

    public void typeInCompanySearch(String text) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(companySearch));
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        input.sendKeys(text);
        wait.until(d -> text.equals(d.findElement(companySearch).getAttribute("value")));
    }

    public void clearCompanySearch() {
        WebElement input = driver.findElement(companySearch);
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        wait.until(d -> "".equals(d.findElement(companySearch).getAttribute("value")));
    }

    public void switchToCompany(String name) {
        openCompanyMenu();
        By switchButton = By.cssSelector(
                ".o_switch_company_menu_dropdown .log_into[aria-label='Switch to "
                        + name + "']");
        driver.findElement(switchButton).click();
        wait.until(d -> name.equals(d.findElement(companyName).getText().trim()));
    }

    public void pressEscape() {
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();
    }

    public void clickOutsideMenu() {
        driver.findElement(topBar).click();
    }

    public void closeAiPanel() {
        pressEscape();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(aiPanel));
    }

    public void closeShortcuts() {
        pressEscape();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(commandPalette));
    }

    public void closePreferencesDialog() {
        driver.findElement(dialogClose).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(preferencesForm));
    }

    public void closeCompanyMenuWithEscape() {
        pressEscape();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(companyMenu));
    }

    public void closeCompanyMenuByOutsideClick() {
        clickOutsideMenu();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(companyMenu));
    }

    public void closeUserMenuByOutsideClick() {
        clickOutsideMenu();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(logoutItem));
    }

    private Boolean isElementDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty()
                && driver.findElement(locator).isDisplayed();
    }

    public void waitForLoginPage() {
        wait.until(d -> d.getCurrentUrl().contains("/web/login"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginForm));
    }

    public Boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("/web/login")
                && !driver.findElements(loginForm).isEmpty()
                && driver.findElement(loginForm).isDisplayed();
    }
}
