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

public class Calendar extends BaseTest {
    String meetingTitle = "Test Meeting QA";
    String editedTitle = "Test Meeting QA Edited";

    @Test
    public void goToOdooCalendar() {

        startBrowser("--window-size=1440,900");
        driver.get(DEMO_URL);

        calendarOdoo();
    }

    @Test(dependsOnMethods = "goToOdooCalendar")
    public void createMeetingTest() {
        createMeeting();
    }

    @Test(dependsOnMethods = "createMeetingTest")
    public void editMeetingTest() {
        editMeeting();
    }

    @Test(dependsOnMethods = "editMeetingTest")
    public void changeViewTest() {
        changeView();
    }

    @Test(dependsOnMethods = "changeViewTest")
    public void searchMeetingTest() {
        searchMeeting();
    }

    @Test(dependsOnMethods = "searchMeetingTest")
    public void deleteMeetingTest() {
        deleteMeeting();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void calendarOdoo() {
        By calendarLink = By.cssSelector("[href=\"/odoo/calendar\"]");
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(calendarLink));
        linkDriver.click();

        By newButton = By.cssSelector(".o-calendar-button-new");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
    }

    public void createMeeting() {
        driver.findElement(By.cssSelector(".o-calendar-button-new")).click();
        By subject = By.cssSelector("input[placeholder=\"e.g. Business Lunch\"]");
        WebElement subjectDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(subject));
        subjectDriver.sendKeys(meetingTitle);
        saveNewMeeting();

        By myMeeting = By.xpath("//div[contains(@class,'o_event')]"
                + "[contains(.,'" + meetingTitle + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.presenceOfElementLocated(myMeeting));
    }

    public void editMeeting() {
        By myMeeting = By.xpath("//div[contains(@class,'o_event')]"
                + "[contains(.,'" + meetingTitle + "')]");
        WebElement meetingDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(myMeeting));
        meetingDriver.click();

        By editButton = By.cssSelector(".o_cw_popover_edit");
        WebElement editDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(editButton));
        editDriver.click();
        By subject = By.cssSelector("input[placeholder=\"e.g. Business Lunch\"]");
        WebElement subjectDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(subject));
        subjectDriver.clear();
        subjectDriver.sendKeys(editedTitle);
        saveEditedMeeting();

        By editedMeeting = By.xpath("//div[contains(@class,'o_event')]"
                + "[contains(.,'" + editedTitle + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(editedMeeting));
    }

    public void saveNewMeeting() {
        clickSave();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.not(ExpectedConditions.urlContains("/new")));
        backToCalendar();
    }

    public void saveEditedMeeting() {
        clickSave();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o_last_breadcrumb_item"), editedTitle));
        backToCalendar();
    }

    public void clickSave() {

        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(saveButton));
        saveDriver.click();
    }

    public void backToCalendar() {
        By backLink = By.cssSelector(".o_breadcrumb .o_back_button a");
        WebElement backDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(backLink));
        backDriver.click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".o_calendar_view")));
    }

    public void changeView() {
        By scaleButton = By.cssSelector(".scale_button_selection");
        driver.findElement(scaleButton).click();
        By monthOption = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Month']");WebElement monthDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(monthOption));
        monthDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(scaleButton, "Month"));

        driver.findElement(scaleButton).click();
        By weekOption = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Week']");
        WebElement weekDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(weekOption));
        weekDriver.click();
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(scaleButton, "Week"));
    }

    public void searchMeeting() {
        By searchBox = By.cssSelector("input.o_searchview_input");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys(editedTitle);
        searchDriver.sendKeys(Keys.ENTER);

        By chip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedTitle + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(chip));
        By editedMeeting = By.xpath("//div[contains(@class,'o_event')]"
                + "[contains(.,'" + editedTitle + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(editedMeeting));

        By removeChip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedTitle + "')]"
                + "//*[contains(@class,'o_facet_remove')]");
        driver.findElement(removeChip).click();
    }

    public void deleteMeeting() {
        By editedMeeting = By.xpath("//div[contains(@class,'o_event')]"
                + "[contains(.,'" + editedTitle + "')]");
        WebElement meetingDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(editedMeeting));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", meetingDriver);

        By popover = By.cssSelector(".o_cw_popover");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(popover));

        By deleteButton = By.cssSelector(".o_cw_popover_delete");
        WebElement deleteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(deleteButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteDriver);

        By confirmDelete = By.cssSelector(".o_dialog .btn-danger");
        WebElement confirmDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(confirmDelete));
        confirmDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.invisibilityOfElementLocated(editedMeeting));
    }
}
