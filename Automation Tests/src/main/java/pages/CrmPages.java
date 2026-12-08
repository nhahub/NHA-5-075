package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CrmPages {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By kanbanView = By.cssSelector(".o_kanban_renderer");
    private final By kanbanCards = By.cssSelector(".o_kanban_record");
    private final By newButton = By.cssSelector(".o-kanban-button-new");
    private final By quickCreateName = By.cssSelector(".o_kanban_quick_create div[name='name'] input");
    private final By addButton = By.cssSelector(".o_kanban_add");
    private final By searchInput = By.cssSelector(".o_searchview_input");
    private final By searchFacet = By.cssSelector(".o_searchview_facet");
    private final By formView = By.cssSelector(".o_form_view");
    private final By nameInput = By.cssSelector(".o_field_widget[name='name'] textarea");
    private final By partnerField = By.cssSelector(".o_field_widget[name='partner_id']");
    private final By saveButton = By.cssSelector(".o_form_button_save");
    private final By cancelButton = By.cssSelector(".o_form_button_cancel");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By listButton = By.cssSelector(".o_switch_view.o_list");
    private final By listView = By.cssSelector(".o_list_view");
    private final By dataRows = By.cssSelector(".o_data_row");
    private final By teamButton = By.cssSelector(".o_cp_team_switcher");
    private final By emailField = By.cssSelector(".o_field_widget[name='email_from']");
    private final By phoneField = By.cssSelector(".o_field_widget[name='phone']");
    private final By revenueField = By.cssSelector(".o_field_widget[name='expected_revenue']");
    private final By views = By.cssSelector(".o_switch_view");
    private final By kanbanButton = By.cssSelector(".o_switch_view.o_kanban");
    private final By generateButton = By.cssSelector(".o_cp_team_switcher, .o_kanban_button_generate");
    private final By dropdownItems = By.cssSelector(".o-dropdown--menu .dropdown-item");
    private final By formStatusBar = By.cssSelector(".o_form_statusbar");

    public CrmPages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public Boolean isPipelineDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(kanbanView)).isDisplayed();
    }

    public String getPipelineText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(kanbanView)).getText();
    }

    public int getCardsCount(){
        wait.until(ExpectedConditions.presenceOfElementLocated(kanbanCards));
        return driver.findElements(kanbanCards).size();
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

    public void createLead(String leadName){
        wait.until(ExpectedConditions.elementToBeClickable(newButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(quickCreateName)).sendKeys(leadName);
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public Boolean isLeadDisplayed(String leadName){
        By card = By.xpath("//*[contains(@class,'o_kanban_record')][contains(.,'" + leadName + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(card)).isDisplayed();
    }

    public void openFirstCard(){
        wait.until(ExpectedConditions.elementToBeClickable(kanbanCards)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(formView));
    }

    public Boolean isFormDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formView)).isDisplayed();
    }

    public Boolean isNameFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).isDisplayed();
    }

    public Boolean isPartnerFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(partnerField)).isDisplayed();
    }

    public void changeLeadName(String newName){
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(nameInput));
        field.click();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(newName);
    }

    public void clickSave(){
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void clickCancel(){
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
    }

    public void clickBreadcrumbBack(){
        By backLink = By.cssSelector(".o_breadcrumb a");
        wait.until(ExpectedConditions.elementToBeClickable(backLink)).click();
    }

    public String getBreadcrumbText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public void switchToListView(){
        wait.until(ExpectedConditions.elementToBeClickable(listButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(listView));
    }

    public int getRowsCount(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(dataRows));
        } catch (Exception e) {
            return 0;
        }
        return driver.findElements(dataRows).size();
    }

    public String getTeamText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(teamButton)).getText();
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public void waitForBreadcrumb(String text){
        wait.until(ExpectedConditions.textToBePresentInElementLocated(breadcrumb, text));
    }

    public Boolean isEmailFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).isDisplayed();
    }

    public Boolean isPhoneFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField)).isDisplayed();
    }

    public Boolean isRevenueFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(revenueField)).isDisplayed();
    }

    public int getViewsCount(){
        wait.until(ExpectedConditions.presenceOfElementLocated(views));
        return driver.findElements(views).size();
    }

    public void switchToKanbanView(){
        wait.until(ExpectedConditions.elementToBeClickable(kanbanButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(kanbanView));
    }

    public Boolean isNewButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(newButton)).isDisplayed();
    }

    public Boolean isGenerateButtonDisplayed(){
        By generate = By.xpath("//button[normalize-space()='Generate']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(generate)).isDisplayed();
    }

    public void openMenuSection(String menuXmlId){
        By section = By.cssSelector(".o_menu_sections [data-menu-xmlid='" + menuXmlId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(section)).click();
    }

    public Boolean isDropdownDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".o-dropdown--menu"))).isDisplayed();
    }

    public String getDropdownItemsText(){
        String all = "";
        for (WebElement item : driver.findElements(dropdownItems)) {
            all = all + item.getText().trim() + " ";
        }
        return all;
    }

    public Boolean isFormStatusBarDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formStatusBar)).isDisplayed();
    }
}
