package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Apps {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String DEMO_URL = "https://master.odoo.com/saas_master/demo/odoo/apps";
    private static final String ODOO_APP_PAGE = "https://www.odoo.com/app/";

    private final By cards = By.cssSelector(".o_modules_kanban .o_kanban_record:not(.o_kanban_ghost)");
    private final By cardName = By.cssSelector(".o_record_main");
    private final By learnMore = By.cssSelector("a.btn[target='_blank']");
    private final By moduleInfo = By.cssSelector("[name='more_info']");
    private final By activate = By.cssSelector("[name='button_immediate_install']");
    private final By moduleForm = By.cssSelector(".o_form_view.o_module_form");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");

    private static final Map<String, String> SLUG_ALIASES = new HashMap<String, String>();
    static {
        SLUG_ALIASES.put("Restaurant", "point-of-sale-restaurant");
        SLUG_ALIASES.put("Point of Sale", "point-of-sale-shop");
        SLUG_ALIASES.put("Timesheets", "timesheet");
        SLUG_ALIASES.put("WhatsApp Messaging", "whatsapp");
        SLUG_ALIASES.put("Product Lifecycle Management (PLM)", "plm");
        SLUG_ALIASES.put("Employee Referral", "referrals");
        SLUG_ALIASES.put("Internet of Things", "iot");
        SLUG_ALIASES.put("Field Service", "planning");
        SLUG_ALIASES.put("Attendances", "employees");
    }

    public Apps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(DEMO_URL);
        waitUntilLoaded();
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cards));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isAppsPage() {
        String url = driver.getCurrentUrl();
        return url.contains("/odoo/apps") && !url.contains("ir.module.module");
    }

    public List<String> getAppNames() {
        List<String> names = new ArrayList<>();
        for (WebElement card : findCards()) {
            String title = title(card);
            if (title != null && !title.trim().isEmpty()) {
                names.add(title.trim());
            }
        }
        return names;
    }

    public boolean hasApp(String appName) {
        return getAppNames().contains(appName);
    }

    public WebElement card(String appName) {
        for (WebElement card : findCards()) {
            if (sameName(title(card), appName)) {
                return card;
            }
        }
        throw new NoSuchElementException("No app card named: " + appName);
    }

    private List<WebElement> findCards() {
        waitUntilLoaded();
        return driver.findElements(cards);
    }

    private String title(WebElement card) {
        List<WebElement> titles = card.findElements(cardName);
        return titles.isEmpty() ? "" : titles.get(0).getAttribute("title");
    }

    public static boolean sameName(String a, String b) {
        return normalize(a).equals(normalize(b));
    }

    public static String normalize(String text) {
        return text == null ? "" : text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
    }

    public boolean hasLearnMore(String appName) {
        return !card(appName).findElements(learnMore).isEmpty();
    }

    public boolean hasModuleInfo(String appName) {
        return !card(appName).findElements(moduleInfo).isEmpty();
    }

    public boolean hasActivate(String appName) {
        return !card(appName).findElements(activate).isEmpty();
    }

    public String getLearnMoreHref(String appName) {
        return card(appName).findElement(learnMore).getAttribute("href");
    }

    public void clickLearnMore(String appName) {
        card(appName).findElement(learnMore).click();
    }

    public void clickModuleInfo(String appName) {
        card(appName).findElement(moduleInfo).click();
    }

    public void clickActivate(String appName) {
        card(appName).findElement(activate).click();
    }

    public List<String> checkCard(String appName) {
        List<String> problems = new ArrayList<>();
        open();

        if (!hasApp(appName)) {
            problems.add("the card is not on the Apps page");
            return problems;
        }

        boolean hasAButton = false;
        if (hasLearnMore(appName)) {
            hasAButton = true;
            String problem = checkLearnMore(appName);
            if (problem != null) {
                problems.add(problem);
            }
        }
        if (hasModuleInfo(appName)) {
            hasAButton = true;
            String problem = checkModuleInfo(appName);
            if (problem != null) {
                problems.add(problem);
            }
        }
        if (hasActivate(appName)) {
            hasAButton = true;
            String problem = checkActivate(appName);
            if (problem != null) {
                problems.add(problem);
            }
        }
        if (!hasAButton) {
            problems.add("the card has no Learn More, Module Info or Activate button");
        }
        return problems;
    }

    private String checkLearnMore(String appName) {
        String href = getLearnMoreHref(appName);
        String expected = slugOf(appName);
        String mainTab = driver.getWindowHandle();
        clickLearnMore(appName);

        String newTab = null;
        try {
            wait.until(d -> d.getWindowHandles().size() > 1);
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(mainTab)) {
                    newTab = handle;
                }
            }
        } catch (TimeoutException e) {
            return "Learn More did not open a new tab (href " + href + ")";
        }

        driver.switchTo().window(newTab);
        String opened;
        try {
            wait.until(ExpectedConditions.urlContains("odoo.com/app/"));
        } catch (TimeoutException e) {

        }
        opened = driver.getCurrentUrl();
        driver.close();
        driver.switchTo().window(mainTab);

        if (!slugOfUrl(opened).equals(expected)) {
            return "Learn More opened " + opened + " but this card's own page is "
                    + ODOO_APP_PAGE + expected + " (href " + href + ")";
        }
        return null;
    }

    private String checkModuleInfo(String appName) {
        clickModuleInfo(appName);

        String url;
        String breadcrumbText;
        try {
            waitUntilModuleInfoPageOpen();
            url = driver.getCurrentUrl();
            breadcrumbText = getBreadcrumbText();
        } catch (TimeoutException e) {
            url = driver.getCurrentUrl();
            open();
            return "Module Info did not open a module page (it stayed on " + url + ")";
        }
        open();

        if (!normalize(breadcrumbText).contains(normalize(appName))) {
            return "Module Info opened " + url + " with the breadcrumb \"" + breadcrumbText + "\"";
        }
        return null;
    }

    private String checkActivate(String appName) {
        clickActivate(appName);
        String landedOn = waitUntilActivateHasAnEffect(appName, 90);
        if (landedOn == null) {
            return "Activate did nothing: still on " + driver.getCurrentUrl()
                    + " and the card still shows Activate";
        }
        return null;
    }

    public void waitUntilModuleInfoPageOpen() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(moduleForm));
        wait.until(d -> isModuleInfoPage());
    }

    public boolean isModuleInfoPage() {
        return driver.getCurrentUrl().contains("ir.module.module");
    }

    public String getBreadcrumbText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public String waitUntilActivateHasAnEffect(String appName, int seconds) {
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        try {
            longWait.until(d -> !isAppsPage() || installedInPlace(appName));
        } catch (TimeoutException e) {
            return null;
        }
        return driver.getCurrentUrl();
    }

    private boolean installedInPlace(String appName) {
        try {
            waitUntilLoaded();
            return card(appName).findElements(activate).isEmpty();
        } catch (RuntimeException e) {
            return false;
        }
    }

    public static String slugOf(String appName) {
        String alias = SLUG_ALIASES.get(appName);
        if (alias != null) {
            return alias;
        }
        return appName.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
    }

    public static String slugOfUrl(String url) {
        if (url == null) return "";

        String path = url.split("\\?")[0];

        if (path.contains("/app/")) {
            path = path.split("/app/")[1];
        }

        return path.replaceAll("/+$", "").toLowerCase();
    }
}
