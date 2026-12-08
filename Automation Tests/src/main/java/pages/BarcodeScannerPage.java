package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BarcodeScannerPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private String siteOrigin = "";
    private final String baseUrl = "https://demo.odoo.com";
    private final String barcodePath = "/odoo/barcode";

    private final By mainMenu = By.xpath("//*[contains(text(),'Operations')]");
    private final By inventoryBtn = By.xpath("//button[contains(.,'Count Inventory')]");
    private final By notification = By.cssSelector(".o_notification");
    private final By barcodeLine = By.cssSelector(".o_barcode_line");
    private final By clientAction = By.cssSelector(".o_barcode_client_action");
    private final By errorDialog = By.cssSelector(".modal .o_error_dialog, .o_error_dialog");

    public BarcodeScannerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void login() {
        driver.get(baseUrl);

        wait.until(ExpectedConditions.urlContains("/odoo"));
        try { Thread.sleep(5000); } catch (InterruptedException ignored) { }
        String current = driver.getCurrentUrl();
        siteOrigin = current.substring(0, current.indexOf("/odoo"));
    }

    public BarcodeScannerPage openHome() {
        driver.get((siteOrigin.isEmpty() ? baseUrl : siteOrigin) + barcodePath);
        wait.until(ExpectedConditions.presenceOfElementLocated(mainMenu));
        return this;
    }

    public boolean isHomeDisplayed() {
        return !driver.findElements(mainMenu).isEmpty();
    }

    public void clickIllustration() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".o_stock_barcode_main_menu .o_barcode_icon, .o_stock_barcode_main_menu img, .o_stock_barcode_main_menu svg"))).click();
    }

    public void openInventoryCount() {
        wait.until(ExpectedConditions.elementToBeClickable(inventoryBtn)).click();
        wait.until(d -> !isHomeDisplayed() || isClientActionDisplayed());
    }

    public void scan(String barcode) {
        Actions actions = new Actions(driver);
        if (barcode != null && !barcode.isEmpty()) actions.sendKeys(barcode);
        actions.sendKeys(Keys.ENTER).perform();
    }

    public boolean waitForNotification() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(notification));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String notificationText() {
        List<WebElement> n = driver.findElements(notification);
        return n.isEmpty() ? "" : n.get(0).getText();
    }

    public boolean hasErrorDialog() {
        return driver.findElements(errorDialog).stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean isClientActionDisplayed() {

        return !driver.findElements(clientAction).isEmpty() || !isHomeDisplayed();
    }

    public int lineCount() {
        return driver.findElements(barcodeLine).size();
    }

    public String pageText() {
        return driver.findElement(By.tagName("body")).getText();
    }

    public boolean pageContains(String text) {
        try {
            wait.until(d -> d.findElement(By.tagName("body")).getText().toLowerCase().contains(text.toLowerCase()));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public double countedQty(String productText) {
        for (WebElement line : driver.findElements(barcodeLine)) {
            if (line.getText().toLowerCase().contains(productText.toLowerCase())) {
                List<WebElement> qty = line.findElements(By.cssSelector(".qty-done, .o_barcode_line_qty, .inventory_quantity"));
                String txt = qty.isEmpty() ? line.getText() : qty.get(0).getText();
                java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+(?:[.,]\\d+)?)").matcher(txt);
                if (m.find()) return Double.parseDouble(m.group(1).replace(',', '.'));
            }
        }
        return -1;
    }

    public String firstLineText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(barcodeLine));
        return driver.findElements(barcodeLine).get(0).getText();
    }

    public double firstLineQty() {
        WebElement line = driver.findElements(barcodeLine).get(0);
        List<WebElement> qty = line.findElements(By.cssSelector(".qty-done, .o_barcode_line_qty, .inventory_quantity"));
        String txt = qty.isEmpty() ? line.getText() : qty.get(0).getText();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+(?:[.,]\\d+)?)").matcher(txt);
        return m.find() ? Double.parseDouble(m.group(1).replace(',', '.')) : -1;
    }
}
