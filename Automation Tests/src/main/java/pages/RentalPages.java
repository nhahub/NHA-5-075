package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RentalPages {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By dashboard = By.cssSelector(".o_dashboard");
    private final By listView = By.cssSelector(".o_list_view");
    private final By tableHeaders = By.cssSelector(".o_list_table thead");
    private final By dataRows = By.cssSelector(".o_list_table tbody tr.o_data_row");
    private final By formView = By.cssSelector(".o_form_view");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By ganttView = By.cssSelector(".o_gantt_renderer");
    private final By ganttControls = By.cssSelector(".o_gantt_renderer_controls");
    private final By dropdownMenu = By.cssSelector(".o-dropdown--menu");
    private final By dropdownItems = By.cssSelector(".o-dropdown--menu .dropdown-item");
    private final By pager = By.cssSelector(".o_pager");
    private final By searchInput = By.cssSelector(".o_searchview_input");
    private final By searchFacets = By.cssSelector(".o_searchview_facet");
    private final By dataRowsFirst = By.cssSelector(".o_list_table tbody tr.o_data_row");

    public RentalPages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getDashboardText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard)).getText();
    }

    public Boolean isListDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(listView)).isDisplayed();
    }

    public String getTableHeaders(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tableHeaders)).getText();
    }

    public int getRowsCount(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(dataRows));
        } catch (Exception e) {
            return 0;
        }
        return driver.findElements(dataRows).size();
    }

    public void openMenuSection(String menuXmlId){
        By section = By.cssSelector(".o_menu_sections [data-menu-xmlid='" + menuXmlId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(section)).click();
    }

    public Boolean isGanttDisplayed(){
        return !driver.findElements(ganttView).isEmpty() || !driver.findElements(ganttControls).isEmpty();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void openFirstRentalOrder(){
        By firstRowNumber = By.cssSelector(".o_list_table tbody tr.o_data_row td:nth-child(2)");
        wait.until(ExpectedConditions.elementToBeClickable(firstRowNumber)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(formView));
    }

    public Boolean isFormDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formView)).isDisplayed();
    }

    public String getBreadcrumbText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public Boolean isDropdownDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownMenu)).isDisplayed();
    }

    public int getDropdownItemsCount(){
        return driver.findElements(dropdownItems).size();
    }

    public void waitForUrlContains(String part){
        wait.until(ExpectedConditions.urlContains(part));
    }

    public String getPagerText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pager)).getText().replaceAll("\\s+", " ");
    }

    public String getDropdownItemsText(){
        String all = "";
        for (org.openqa.selenium.WebElement item : driver.findElements(dropdownItems)) {
            all = all + item.getText().trim() + " ";
        }
        return all;
    }

    public void search(String text){
        org.openqa.selenium.WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.sendKeys(text);
        input.sendKeys(org.openqa.selenium.Keys.ENTER);
        wait.until(ExpectedConditions.presenceOfElementLocated(searchFacets));
    }

    public int getSearchFacetsCount(){
        return driver.findElements(searchFacets).size();
    }

    public int getListRowsCount(){
        return driver.findElements(dataRowsFirst).size();
    }
}
