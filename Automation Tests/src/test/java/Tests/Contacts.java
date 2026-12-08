package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Contacts extends BaseTest {
    String contactName = "Test Contact QA";
    String contactEmail = "qa.test@example.com";
    String contactPhone = "0100000000";
    String newPhone = "0111111111";

    @Test
    public void goToOdooContacts() {

        startBrowser("--window-size=1440,900");
        driver.get(DEMO_URL);

        contactsOdoo();
    }

    @Test(dependsOnMethods = "goToOdooContacts")
    public void createContactTest() {
        createContact();
    }

    @Test(dependsOnMethods = "createContactTest")
    public void editContactTest() {
        editContact();
    }

    @Test(dependsOnMethods = "editContactTest")
    public void searchContactTest() {
        searchContact();
    }

    @Test(dependsOnMethods = "searchContactTest")
    public void deleteContactTest() {
        deleteContact();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void contactsOdoo() {
        By contactsLink = By.cssSelector("[href=\"/odoo/contacts\"]");
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(contactsLink));
        linkDriver.click();

        By newButton = By.cssSelector(".o_list_button_add");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
    }

    public void createContact() {
        driver.findElement(By.cssSelector(".o_list_button_add")).click();

        By nameBox = By.cssSelector("input[placeholder='Name (company or person)']");
        WebElement nameDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(nameBox));
        nameDriver.click();
        nameDriver.sendKeys(contactName);
        driver.findElement(By.cssSelector("input[placeholder='Email']"))
                .sendKeys(contactEmail);
        driver.findElement(By.cssSelector("input[placeholder='Phone']"))
                .sendKeys(contactPhone);
        saveContact();
        backToList();

        findContact();
    }

    public void editContact() {
        openContact();
        By phoneBox = By.cssSelector("input[placeholder='Phone']");
        WebElement phoneDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(phoneBox));
        phoneDriver.clear();
        phoneDriver.sendKeys(newPhone);
        saveContact();
        backToList();

        findContact();
        By myRow = By.xpath("//tr[contains(@class,'o_data_row')]"
                + "[contains(.,'" + contactName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(myRow, newPhone));
        removeSearch();
    }

    public void searchContact() {
        By searchBox = By.cssSelector("input.o_searchview_input");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys(contactName);
        searchDriver.sendKeys(Keys.ENTER);

        By chip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + contactName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(chip));
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o_pager"), "1-1 / 1"));
    }

    public void deleteContact() {

        By myRow = By.xpath("//tr[contains(@class,'o_data_row')]"
                + "[contains(.,'" + contactName + "')]");
        WebElement rowDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myRow));
        WebElement checkbox = rowDriver.findElement(
                By.cssSelector(".o_list_record_selector input"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", checkbox);

        By actionsMenu = By.cssSelector(".o_cp_action_menus .dropdown-toggle");
        WebElement menuDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(actionsMenu));
        menuDriver.click();
        By deleteItem = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Delete']");
        WebElement deleteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(deleteItem));
        deleteDriver.click();

        By confirmDelete = By.cssSelector(".o_dialog .btn-danger");
        WebElement confirmDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(confirmDelete));
        confirmDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(myRow));
    }

    public void saveContact() {
        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(saveButton));
        saveDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.not(ExpectedConditions.urlContains("/new")));
    }

    public void backToList() {
        By backLink = By.cssSelector(".o_breadcrumb .o_back_button a");
        WebElement backDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(backLink));
        backDriver.click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".o_list_renderer")));
    }

    public void openContact() {
        findContact();

        By nameCell = By.xpath("//tr[contains(@class,'o_data_row')]"
                + "[contains(.,'" + contactName + "')]"
                + "//td[@name='complete_name']");
        WebElement cellDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(nameCell));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", cellDriver);
        By phoneBox = By.cssSelector("input[placeholder='Phone']");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(phoneBox));
    }

    public void findContact() {
        By searchBox = By.cssSelector("input.o_searchview_input");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys(contactName);
        searchDriver.sendKeys(Keys.ENTER);
        By myRow = By.xpath("//tr[contains(@class,'o_data_row')]"
                + "[contains(.,'" + contactName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myRow));
    }

    public void removeSearch() {

        By remove = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + contactName + "')]"
                + "//*[contains(@class,'o_facet_remove')]");
        WebElement removeDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(remove));
        removeDriver.click();
    }
}
