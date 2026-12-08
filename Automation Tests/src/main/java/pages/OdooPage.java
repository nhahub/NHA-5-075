package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.ArrayList;
import java.time.Duration;
import java.util.List;

public class OdooPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By errorDialog = By.cssSelector(".o_error_dialog");
    private final By operationsText = By.xpath("//*[contains(text(),'Operations')]");
    private final By banner = By.xpath("//*[contains(@class,'alert-info')][contains(.,'demo data sheet')]");

    public OdooPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void openSite(){
        driver.get("https://demo.odoo.com");
        wait.until(ExpectedConditions.urlContains("/odoo"));
        sleep(5000);
    }

    public void openBarcode() {
        String current = driver.getCurrentUrl();
        String root = current.substring(0, current.indexOf("/odoo"));
        driver.get(root + "/odoo/barcode");
        wait.until(ExpectedConditions.presenceOfElementLocated(operationsText));
    }

    public WebElement button(String text) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//button[contains(.,'" + text + "')]")));
    }

    public WebElement removeButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Remove it')]")));
    }
    public void closeChromeInternalTabs() {
        sleep(3000);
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
    public boolean hasError() {
        return driver.findElements(errorDialog).size() > 0;
    }

    public List<WebElement> banner() {
        return driver.findElements(banner);
    }

    public void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
