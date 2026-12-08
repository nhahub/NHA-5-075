package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PosPages {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By shopCards = By.cssSelector(".o_kanban_record");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By openRegisterButtons = By.xpath("//*[self::button or self::a][normalize-space()='Open Register']");
    private final By kioskButton = By.xpath("//*[self::button or self::a][normalize-space()='Start Kiosk']");
    private final By dropdownMenu = By.cssSelector(".o-dropdown--menu");
    private final By dataRows = By.cssSelector(".o_data_row");
    private final By tableHeaders = By.cssSelector(".o_list_table thead");
    private final By pager = By.cssSelector(".o_pager");
    private final By dropdownItems = By.cssSelector(".o-dropdown--menu .dropdown-item");

    public PosPages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public Boolean isDashboardDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shopCards)).isDisplayed();
    }

    public String getBreadcrumbText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public int getShopsCount(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(shopCards));
        } catch (Exception e) {
            return 0;
        }
        return driver.findElements(shopCards).size();
    }

    public int getOpenRegisterButtonsCount(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(openRegisterButtons));
        } catch (Exception e) {
            return 0;
        }
        int count = 0;
        for (WebElement button : driver.findElements(openRegisterButtons)) {
            if (button.isDisplayed()) {
                count++;
            }
        }
        return count;
    }

    public Boolean isKioskButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(kioskButton)).isDisplayed();
    }

    public void openMenuSection(String menuXmlId){
        By section = By.cssSelector(".o_menu_sections [data-menu-xmlid='" + menuXmlId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(section)).click();
    }

    public Boolean isDropdownDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownMenu)).isDisplayed();
    }

    public void clickDropdownItem(String itemName){
        By item = By.xpath("//div[contains(@class,'o-dropdown--menu')]//*[contains(@class,'dropdown-item')][normalize-space()='" + itemName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(item)).click();
    }

    public int getRowsCount(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(dataRows));
        } catch (Exception e) {
            return 0;
        }
        return driver.findElements(dataRows).size();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void waitForUrlContains(String part){
        wait.until(ExpectedConditions.urlContains(part));
    }

    public String getTableHeaders(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tableHeaders)).getText();
    }

    public String getPagerText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pager)).getText().replaceAll("\\s+", " ");
    }

    public String getDropdownItemsText(){
        String all = "";
        for (WebElement item : driver.findElements(dropdownItems)) {
            all = all + item.getText().trim() + " ";
        }
        return all;
    }
}
