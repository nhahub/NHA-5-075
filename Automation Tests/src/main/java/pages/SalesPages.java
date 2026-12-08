package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SalesPages {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By listView = By.cssSelector(".o_list_view");
    private final By tableHeaders = By.cssSelector(".o_list_table thead");
    private final By dataRows = By.cssSelector(".o_list_table tbody tr.o_data_row");
    private final By pager = By.cssSelector(".o_pager");
    private final By searchInput = By.cssSelector(".o_searchview_input");
    private final By searchFacet = By.cssSelector(".o_searchview_facet");
    private final By newButton = By.cssSelector(".o_list_button_add");
    private final By dropdownMenu = By.cssSelector(".o-dropdown--menu");
    private final By formView = By.cssSelector(".o_form_view");
    private final By partnerInput = By.cssSelector(".o_field_widget[name='partner_id'] input");
    private final By autocompleteItems = By.cssSelector(".o-autocomplete--dropdown-item");
    private final By saveButton = By.cssSelector(".o_form_button_save");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By kanbanButton = By.cssSelector(".o_switch_view.o_kanban");
    private final By kanbanView = By.cssSelector(".o_kanban_renderer");
    private final By kanbanCards = By.cssSelector(".o_kanban_record");
    private final By orderLines = By.cssSelector(".o_field_widget[name='order_line']");
    private final By validityDate = By.cssSelector(".o_field_widget[name='validity_date']");
    private final By calendarButton = By.cssSelector(".o_switch_view.o_calendar");
    private final By calendarView = By.cssSelector(".o_calendar_view, .o_calendar_renderer");
    private final By formStatusBar = By.cssSelector(".o_form_statusbar");
    private final By dropdownItems = By.cssSelector(".o-dropdown--menu .dropdown-item");

    public SalesPages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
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

    public String getPagerText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pager)).getText().replaceAll("\\s+", " ");
    }

    public void search(String text){
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.presenceOfElementLocated(searchFacet));
    }

    public int getSearchFacetsCount(){
        return driver.findElements(searchFacet).size();
    }

    public String getFirstRowCustomer(){
        List<WebElement> headers = driver.findElements(By.cssSelector(".o_list_table thead th"));
        int customerIndex = 0;
        for (int i = 0; i < headers.size(); i++) {
            if (headers.get(i).getText().trim().equals("Customer")) {
                customerIndex = i;
            }
        }
        WebElement firstRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".o_list_table tbody tr.o_data_row")));
        return firstRow.findElements(By.tagName("td")).get(customerIndex).getText().trim();
    }

    public void clickNewButton(){
        wait.until(ExpectedConditions.elementToBeClickable(newButton)).click();
    }

    public Boolean isDropdownDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownMenu)).isDisplayed();
    }

    public void clickDropdownItem(String itemName){
        By item = By.xpath("//div[contains(@class,'o-dropdown--menu')]//*[contains(@class,'dropdown-item')][normalize-space()='" + itemName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(item)).click();
    }

    public Boolean isFormDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formView)).isDisplayed();
    }

    public Boolean isPartnerFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(partnerInput)).isDisplayed();
    }

    public void fillCustomer(String customer){
        wait.until(ExpectedConditions.elementToBeClickable(partnerInput)).sendKeys(customer);
    }

    public String pickFirstAutocomplete(){
        wait.until(ExpectedConditions.presenceOfElementLocated(autocompleteItems));
        for (WebElement item : driver.findElements(autocompleteItems)) {
            if (item.isDisplayed()) {
                String value = item.getText().trim();
                item.click();
                return value;
            }
        }
        return "";
    }

    public void clickSave(){
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public String getBreadcrumbText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void openFirstQuotation(){
        By firstRowNumber = By.cssSelector(".o_list_table tbody tr.o_data_row td:nth-child(2)");
        wait.until(ExpectedConditions.elementToBeClickable(firstRowNumber)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(formView));
    }

    public void switchToKanbanView(){
        wait.until(ExpectedConditions.elementToBeClickable(kanbanButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(kanbanView));
    }

    public int getKanbanCardsCount(){
        return driver.findElements(kanbanCards).size();
    }

    public void openMenuSection(String menuXmlId){
        By section = By.cssSelector(".o_menu_sections [data-menu-xmlid='" + menuXmlId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(section)).click();
    }

    public void waitForUrlContains(String part){
        wait.until(ExpectedConditions.urlContains(part));
    }

    public void waitForBreadcrumb(String text){
        wait.until(ExpectedConditions.textToBePresentInElementLocated(breadcrumb, text));
    }

    public Boolean isOrderLineDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderLines)).isDisplayed();
    }

    public Boolean isValidityDateDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(validityDate)).isDisplayed();
    }

    public void switchToCalendarView(){
        wait.until(ExpectedConditions.elementToBeClickable(calendarButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(calendarView));
    }

    public Boolean isStatusBarDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formStatusBar)).isDisplayed();
    }

    public String getDropdownItemsText(){
        String all = "";
        for (WebElement item : driver.findElements(dropdownItems)) {
            all = all + item.getText().trim() + " ";
        }
        return all;
    }

    public String getFirstRowNumber(){
        By firstRowNumber = By.cssSelector(".o_list_table tbody tr.o_data_row td:nth-child(2)");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstRowNumber)).getText().trim();
    }
}
