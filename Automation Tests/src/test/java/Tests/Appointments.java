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

public class Appointments extends BaseTest {
    String typeName = "Test Appointment QA";
    String editedName = "Test Appointment QA Edited";

    @Test
    public void goToOdooAppointments() {

        startBrowser("--window-size=1440,900");
        driver.get(DEMO_URL);

        appointmentsOdoo();
    }

    @Test(dependsOnMethods = "goToOdooAppointments")
    public void createAppointmentTest() {
        createAppointment();
    }

    @Test(dependsOnMethods = "createAppointmentTest")
    public void previewAppointmentTest() {
        previewAppointment();
    }

    @Test(dependsOnMethods = "previewAppointmentTest")
    public void editAppointmentTest() {
        editAppointment();
    }

    @Test(dependsOnMethods = "editAppointmentTest")
    public void searchAppointmentTest() {
        searchAppointment();
    }

    @Test(dependsOnMethods = "searchAppointmentTest")
    public void deleteAppointmentTest() {
        deleteAppointment();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void appointmentsOdoo() {
        By appointmentsLink = By.cssSelector("[href=\"/odoo/appointments\"]");
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(appointmentsLink));
        linkDriver.click();

        By newButton = By.cssSelector(".o-kanban-button-new");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
    }

    public void createAppointment() {
        driver.findElement(By.cssSelector(".o-kanban-button-new")).click();

        By meetingPreset = By.xpath("//button[contains(@class,"
                + "'o_appointment_template_card')][contains(.,'Meeting')]");
        WebElement presetDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(meetingPreset));
        presetDriver.click();
        By nameBox = By.cssSelector("textarea[placeholder='e.g. \"Technical Demo\"']");
        WebElement nameDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(nameBox));
        nameDriver.clear();
        nameDriver.sendKeys(typeName);
        saveAppointment(typeName);
        backToList();

        By myCard = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + typeName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myCard));
    }

    public void previewAppointment() {
        openConfigure(typeName);

        By previewButton = By.cssSelector("button[name='action_customer_preview']");
        WebElement previewDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(previewButton));
        previewDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.urlContains("/appointment/"));
        By page = By.tagName("body");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(page, typeName));
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(page, "Pick a Time"));

        driver.navigate().back();
        By nameBox = By.cssSelector("textarea[placeholder='e.g. \"Technical Demo\"']");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(nameBox));
    }

    public void editAppointment() {
        By nameBox = By.cssSelector("textarea[placeholder='e.g. \"Technical Demo\"']");
        WebElement nameDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(nameBox));
        nameDriver.clear();
        nameDriver.sendKeys(editedName);
        saveAppointment(editedName);
        backToList();

        By myCard = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myCard));
    }

    public void saveAppointment(String name) {
        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(saveButton));
        saveDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o_last_breadcrumb_item"), name));
    }

    public void backToList() {By backLink = By.cssSelector(".o_breadcrumb .o_back_button a");
        WebElement backDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(backLink));
        backDriver.click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".o_kanban_renderer")));
    }

    public void openConfigure(String name) {

        By configure = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + name + "')]"
                + "//button[normalize-space(.)='Configure']");
        WebElement configureDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(configure));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", configureDriver);
        By nameBox = By.cssSelector("textarea[placeholder='e.g. \"Technical Demo\"']");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(nameBox));
    }

    public void searchAppointment() {
        By searchBox = By.cssSelector("input.o_searchview_input");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys(editedName);
        searchDriver.sendKeys(Keys.ENTER);

        By chip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(chip));
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o_pager"), "1-1 / 1"));

        By removeChip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedName + "')]"
                + "//*[contains(@class,'o_facet_remove')]");
        driver.findElement(removeChip).click();
    }

    public void deleteAppointment() {
        openConfigure(editedName);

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

        By myCard = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(myCard));
    }
}
